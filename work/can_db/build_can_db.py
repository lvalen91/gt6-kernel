#!/usr/bin/env python3
# SPDX-License-Identifier: GPL-2.0-only
"""Build the GT6 Jeep JT CAN database (TSV + DBC).

Inputs:
  --vp4r-json   CAN data-log definition JSON extracted from the third-party
                VP4R eMMC image (see re/can/can_sources.tsv).
  --owner-log   gs_usb capture logs from field_20261222_can_wake (repeatable).
  --jlcan-dbc   community DBC files (jlcan, UNVERIFIED), name reference only.
  --out         output directory (re/can).

Message sets taken from the JSON: PNET (JSON key; the expansion "PowerNet"
is INFERENCE), VL55 and VL49.  Priority for the DBC: VL55 > PNET.  VL49 rows
stay in the TSV only.  VL55 = JT and VL49 = JL are INFERENCE (VL49 = 0x31,
the JL code path in re/hardware_spec/vp4r_camera_selection.tsv; VL55 = 0x37).

DLC: the JSON has no DLC.  For CAN-IHS IDs the DLC comes from the owner logs
(RUNTIME) or from the CAN-box firmware TX setup (RAW, FW_DLC).  All other
messages use DLC 8, and the TSV marks it as assumed.
"""
import argparse
import collections
import json
import os
import re
import statistics

import logging

import cantools
from cantools.database.can import Database, Message, Signal

# The map of the JSON BusType to a bus name is INFERENCE (re/can/can_sources.tsv).
BUS_NAME = {"BCAN": "CAN-IHS", "CCAN": "CAN-C"}

# DLC of the CAN-box TX frames (CAN1, CAN-IHS): "movs rN,#dlc; strb rN,[rB,#k+10]"
# after the StdId store at [rB,#k] in the decoded firmware
# source/firmware/canbox_20261223/simplecanupdate_decoded_0x08001000.bin
# (sha256 1f7b8570994d5756...).  Value: (DLC, address of the DLC store).
FW_DLC = {
    0x12B: (1, 0x08006F86), 0x243: (6, 0x08006B02), 0x252: (8, 0x08006FE0),
    0x273: (8, 0x08006C40), 0x2D3: (8, 0x0800290E), 0x2D4: (8, 0x08002992),
    0x302: (8, 0x080028C4), 0x30F: (7, 0x08006EBE), 0x314: (3, 0x08007C14),
    0x317: (8, 0x08007064), 0x328: (8, 0x08007344), 0x342: (5, 0x0800288E),
    0x350: (8, 0x08007C6C), 0x35C: (6, 0x08007B94), 0x3A0: (8, 0x08006B84),
    0x43C: (8, 0x080027D4), 0x43F: (8, 0x0800281A),
}

# Owner capture: 0x122 is the owner TX; the other IDs are CAN-box TX frames.
OWNER_TX = {0x122: "owner gs_usb adapter (RUNTIME: 01_tx122_125k.log:1 TX 0x122#4402000000000000)"}
# Raw basis: each of the 13 IDs is a StdId immediate in a CanTxMsg setup of the
# decoded firmware, with the same DLC (FW_DLC).  Payload stores that equal the
# owner frames: 0x273 D3..D5 = 04 20 50 (0x08006C5A-0x08006C68), 0x302 RAM
# template 00 02 00 00 08 00 00 00 (strb at 0x080028CA-0x080028EE), 0x3A0 D4 = 0x20
# (0x08006B9E), 0x12B D0 = 0x03 (0x08006F92).
CANBOX_TX = ("GT6 CAN box (INFERENCE: StdId and DLC immediates in the TX setup of the decoded "
             "CAN-box firmware, sha256 1f7b8570994d5756..., FW_DLC in work/can_db/build_can_db.py; "
             "payload stores for 0x12B, 0x273, 0x302, 0x3A0 equal the owner frames)")

LABEL_DEF = "definition: RAW (third-party VP4R image QR39.5), INFERENCE for the owner's vehicle"


def frame_id(raw):
    """Return (id, extended). Bit 31 set is the DBC extended-frame flag."""
    if raw & 0x80000000:
        return raw & 0x1FFFFFFF, True
    return raw, raw > 0x7FF


def signal_is_signed(s):
    """Raw minimum below zero means a signed raw value (rule, not a JSON field)."""
    factor = s.get("Factor") or 1
    try:
        return (s["MinVal"] - s["Offset"]) / factor < 0
    except (KeyError, TypeError, ZeroDivisionError):
        return False


def motorola_shift(start, length):
    """Right shift of a motorola signal in a big-endian 64-bit word."""
    return 63 - ((start // 8) * 8 + (7 - start % 8) + length - 1)


def motorola_start_from_shift(shift, length):
    msb = 63 - shift - length + 1
    return (msb // 8) * 8 + (7 - msb % 8)


def fix_signal(s):
    """Return (signal, note). Correct only clear inconsistencies in the JSON."""
    s = dict(s)
    notes = []
    mask = s.get("SignalMask")
    if mask and mask + 1 & mask == 0 and mask.bit_length() > s["Bitwidth"]:
        notes.append("Bitwidth %d -> %d from SignalMask 0x%X" % (s["Bitwidth"], mask.bit_length(), mask))
        s["Bitwidth"] = mask.bit_length()
    rs = s.get("SignalRightShift")
    if rs is not None:
        if s["ByteOrder"] == 0 and motorola_shift(s["DBCStartBit"], s["Bitwidth"]) != rs:
            new = motorola_start_from_shift(rs, s["Bitwidth"])
            if 0 <= new <= 63 and mask and mask.bit_length() == s["Bitwidth"]:
                notes.append("DBCStartBit %d -> %d from SignalRightShift %d" % (s["DBCStartBit"], new, rs))
                s["DBCStartBit"] = new
            else:
                notes.append("DBCStartBit %d disagrees with SignalRightShift %d (not corrected)" % (s["DBCStartBit"], rs))
        elif s["ByteOrder"] == 1 and s["DBCStartBit"] != rs:
            notes.append("DBCStartBit %d disagrees with SignalRightShift %d (not corrected)" % (s["DBCStartBit"], rs))
    return s, "; ".join(notes)


def signal_bits(s):
    if s["ByteOrder"] == 1:
        return set(range(s["DBCStartBit"], s["DBCStartBit"] + s["Bitwidth"]))
    out, b = set(), s["DBCStartBit"]
    for _ in range(s["Bitwidth"]):
        out.add(b)
        b = b + 15 if b % 8 == 0 else b - 1
    return out


def load_vp4r(path):
    """Return (set, message, [(signal, note, in_dbc)]) and the skip counts."""
    j = json.load(open(path))
    sets = [("PNET", j["PNET"]["Messages"])]
    for e in j["VehicleLineData"]:
        if e["VehicleLine"] in (55, 49):
            sets.append(("VL%d" % e["VehicleLine"], e["Messages"]))
    out = []
    skipped, dups = [], []
    for name, msgs in sets:
        for m in msgs:
            if m["MessageName"] == "GLOB_CON_FAKE":
                continue
            sigs = {}
            for s in m["Signals"]:
                if "DBCStartBit" not in s or s.get("ByteOrder") is None:
                    skipped.append("%s %s %s" % (name, m["MessageName"], s.get("SignalName")))
                    continue
                if s["SignalName"] not in sigs:
                    sigs[s["SignalName"]] = fix_signal(s)
                else:
                    dups.append("%s %s %s" % (name, m["MessageName"], s["SignalName"]))
            # A message with signals that share bits (for example IC_SRT, probably
            # multiplexed, selector UNKNOWN) keeps all its signals in the TSV and
            # none in the DBC.  A signal with an inconsistent layout that the
            # script does not correct is not in the DBC.
            used = set()
            overlap = False
            for sig, note in sigs.values():
                bits = signal_bits(sig)
                if bits & used or max(bits) > 63:
                    overlap = True
                used |= bits
            final = []
            for sig, note in sigs.values():
                if overlap:
                    final.append((sig, note, "no (message has bit overlap; multiplexed? selector UNKNOWN)"))
                elif "not corrected" in note:
                    final.append((sig, note, "no (layout UNKNOWN: inconsistent, not corrected)"))
                else:
                    final.append((sig, note, "yes"))
            out.append((name, m, final))
    return out, skipped, dups


def load_owner(paths):
    """Frame counts, receive-time intervals, payloads and DLCs per ID.

    The times are host receive times of the gs_usb adapter.  Lines marked "E"
    are error frames (keepalive.py writes "E" for m.is_error_frame); the
    regular expression accepts only "-" lines.
    """
    times = collections.defaultdict(list)
    payload = {}
    dlcs = collections.defaultdict(set)
    # 0x328 segment 1 is the only segment with D1 bit 6 set (owner logs: 2041...).
    seg1 = collections.defaultdict(list)
    for p in paths:
        for line in open(p, errors="replace"):
            mo = re.match(r"\s*([\d.]+)\s+-\s+([0-9A-Fa-f]{3,8})#([0-9A-Fa-f]*)", line)
            if not mo:
                continue
            cid = int(mo.group(2), 16)
            times[(os.path.basename(p), cid)].append(float(mo.group(1)))
            payload.setdefault(cid, collections.Counter())[mo.group(3).upper()] += 1
            dlcs[cid].add(len(mo.group(3)) // 2)
            data = bytes.fromhex(mo.group(3))
            if cid == 0x328 and len(data) > 1 and data[1] & 0x40:
                seg1[(os.path.basename(p), cid)].append(float(mo.group(1)))
    stats = {}
    for (f, cid), t in times.items():
        d = [b - a for a, b in zip(t, t[1:]) if b > a]
        st = stats.setdefault(cid, {"count": 0, "periods": [], "files": set()})
        st["count"] += len(t)
        st["periods"] += d
        st["files"].add(f)
    for cid, st in stats.items():
        st["dlc"] = dlcs[cid]
    for (f, cid), t in seg1.items():
        stats[cid].setdefault("seg1_periods", []).extend(b - a for a, b in zip(t, t[1:]) if b > a)
    return stats, payload


def period_text(cid, o):
    if not o:
        return ""
    if cid == 0x122:
        return "owner TX, 0.100 planned"
    if o.get("seg1_periods"):
        # Segmented message (0x328): the period of segment 1 is the message period.
        return "%.3f (4-segment message; median gap between frames %.3f)" % (
            statistics.median(o["seg1_periods"]), statistics.median(o["periods"]))
    return "%.3f" % statistics.median(o["periods"]) if o["periods"] else ""


def dlc_for(bus, cid, owner):
    """Return (dlc, source) for a message."""
    o = owner.get(cid) if bus == "BCAN" else None
    if o and len(o["dlc"]) == 1:
        d = next(iter(o["dlc"]))
        fw = FW_DLC.get(cid)
        extra = "" if not fw else (
            "; firmware DLC %d at 0x%08X (RAW)%s" % (fw[0], fw[1], "" if fw[0] == d else " CONFLICT"))
        return d, "owner logs (RUNTIME)" + extra
    if bus == "BCAN" and cid in FW_DLC:
        d, a = FW_DLC[cid]
        return d, "CAN-box firmware TX setup, DLC store at 0x%08X (RAW)" % a
    return 8, "assumed 8 (UNKNOWN: the JSON has no DLC)"


def load_jlcan(paths):
    names = {}
    for p in paths:
        db = cantools.database.load_file(p, strict=False)
        for m in db.messages:
            names.setdefault(m.frame_id, []).append("%s (%s)" % (m.name, os.path.basename(p)))
    return names


def main():
    ap = argparse.ArgumentParser()
    ap.add_argument("--vp4r-json", required=True)
    ap.add_argument("--owner-log", action="append", default=[])
    ap.add_argument("--jlcan-dbc", action="append", default=[])
    ap.add_argument("--out", required=True)
    a = ap.parse_args()
    logging.getLogger("cantools").setLevel(logging.ERROR)

    vp4r, skipped, dups = load_vp4r(a.vp4r_json)
    owner, payload = load_owner(a.owner_log)
    jl = load_jlcan(a.jlcan_dbc)

    msg_rows, sig_rows = [], []
    chosen = {}
    for setname, m, sigs in vp4r:
        key = (m["BusType"], m["MessageID"])
        if setname == "VL55" or (setname == "PNET" and key not in chosen):
            chosen[key] = (setname, m, sigs)
        elif setname == "PNET" and chosen[key][0] != "VL55":
            chosen[key] = (setname, m, sigs)
    for setname, m, sigs in vp4r:
        cid, ext = frame_id(m["MessageID"])
        bus = m["BusType"]
        o = owner.get(cid) if bus == "BCAN" else None
        in_dbc = chosen.get((bus, m["MessageID"]), (None,))[0] == setname and setname != "VL49"
        msg_rows.append([
            BUS_NAME[bus], bus, ("0x%08X" % cid) if ext else ("0x%03X" % cid), str(cid),
            m["MessageName"], setname,
            str(m.get("MessageType")), str(len(sigs)),
            str(o["count"]) if o else "0",
            period_text(cid, o),
            "; ".join(x + " UNVERIFIED" for x in jl.get(cid, [])),
            "yes" if in_dbc else "no",
        ] + [str(x) for x in dlc_for(bus, cid, owner)] + [
            LABEL_DEF + "; bus: INFERENCE (map of bus_vp4r); owner_frames, "
            "owner_median_period_s: RUNTIME; jlcan_name: UNVERIFIED; dlc: see dlc_source",
        ])
        for s, note, in_sig in sigs:
            nrange = s.get("MinVal") == 0 and s.get("MaxVal") == 0
            sig_rows.append([
                BUS_NAME[bus], ("0x%08X" % cid) if ext else ("0x%03X" % cid), m["MessageName"],
                setname, s["SignalName"],
                str(s["DBCStartBit"]), str(s["Bitwidth"]),
                "motorola" if s["ByteOrder"] == 0 else "intel",
                "unsigned (UNKNOWN: no range)" if nrange else
                ("signed" if signal_is_signed(s) else "unsigned"),
                repr(s.get("Factor")), repr(s.get("Offset")), repr(s.get("MinVal")), repr(s.get("MaxVal")),
                repr(s.get("DefaultValue")), str(s.get("SignalDataType", "")),
                str(s.get("TransferFunction", "")), str(s.get("SignalID", "")),
                in_sig,
                note,
                LABEL_DEF + "; signedness by rule (INFERENCE)" + (
                    "" if not note else "; inconsistent, not corrected" if "->" not in note
                    else "; correction INFERENCE"),
            ])

    # Owner-observed IDs on CAN-IHS (125 kbit/s), with or without a definition.
    obs_rows = []
    for cid, st in sorted(owner.items()):
        known = [r[4] + " (" + r[5] + ")" for r in msg_rows if r[1] == "BCAN" and int(r[3]) == cid]
        # Top 3 payloads; 0x328 lists all 4 segments.
        top = payload[cid].most_common(4 if cid == 0x328 else 3)
        dlc, dlc_src = dlc_for("BCAN", cid, owner)
        obs_rows.append([
            "CAN-IHS", "0x%03X" % cid, str(st["count"]),
            period_text(cid, st),
            " ".join("%s:%d" % (p, n) for p, n in top),
            "; ".join(known), "; ".join(x + " UNVERIFIED" for x in jl.get(cid, [])),
            ",".join(sorted(st["files"])),
            str(dlc), dlc_src,
            OWNER_TX.get(cid, CANBOX_TX),
            "frames, median_period_s, top_payloads, files, dlc: RUNTIME (owner capture; "
            "periods from host receive times); vp4r_definition: " + LABEL_DEF.split(": ", 1)[1]
            + "; jlcan_name: UNVERIFIED; transmitter: see the column",
        ])

    os.makedirs(a.out, exist_ok=True)
    def write(name, hdr, rows):
        with open(os.path.join(a.out, name), "w") as f:
            f.write("\t".join(hdr) + "\n")
            for r in rows:
                f.write("\t".join(x.replace("\t", " ") for x in r) + "\n")
    write("can_messages.tsv",
          ["bus", "bus_vp4r", "id_hex", "id_dec", "message", "set", "message_type", "signals",
           "owner_frames", "owner_median_period_s", "jlcan_name", "in_jt_dbc", "dlc", "dlc_source",
           "label"], msg_rows)
    write("can_signals.tsv",
          ["bus", "id_hex", "message", "set", "signal", "dbc_start_bit", "length", "byte_order",
           "signedness", "factor", "offset", "min", "max", "default", "data_type",
           "transfer_function", "signal_id", "in_dbc_signal", "correction", "label"], sig_rows)
    write("can_owner_observed.tsv",
          ["bus", "id_hex", "frames", "median_period_s", "top_payloads", "vp4r_definition",
           "jlcan_name", "files", "dlc", "dlc_source", "transmitter", "label"], obs_rows)

    # DBC per bus.
    for bus in ("BCAN", "CCAN"):
        messages = []
        names_used = set()
        for (b, cid), (setname, m, sigs) in sorted(chosen.items()):
            if b != bus:
                continue
            signals = []
            for s, note, in_sig in sigs:
                if in_sig != "yes":
                    continue
                nrange = s.get("MinVal") == 0 and s.get("MaxVal") == 0
                signals.append(Signal(
                    name=s["SignalName"], start=s["DBCStartBit"], length=s["Bitwidth"],
                    byte_order="big_endian" if s["ByteOrder"] == 0 else "little_endian",
                    is_signed=signal_is_signed(s),
                    conversion=cantools.database.conversion.BaseConversion.factory(
                        scale=s.get("Factor") or 1, offset=s.get("Offset") or 0),
                    minimum=None if nrange else s.get("MinVal"),
                    maximum=None if nrange else s.get("MaxVal"),
                    comment="VP4R %s SignalID %s; RAW third-party, INFERENCE for owner vehicle%s"
                    % (setname, s.get("SignalID"), "; " + note if note else "")))
            fid, ext = frame_id(cid)
            name = m["MessageName"]
            if name in names_used:
                name = "%s_%03X" % (name, fid)
            names_used.add(name)
            dlc, dlc_src = dlc_for(bus, fid, owner)
            messages.append(Message(frame_id=fid, name=name, length=dlc,
                                    is_extended_frame=ext, signals=signals, strict=False,
                                    comment="Source: third-party VP4R image QR39.5, set %s; DLC: %s%s"
                                    % (setname, dlc_src,
                                       "; transmitter in the owner capture: " + OWNER_TX.get(fid, CANBOX_TX)
                                       if bus == "BCAN" and fid in owner else "")))
        if bus == "BCAN":
            have = {mm.frame_id for mm in messages}
            for cid in sorted(owner):
                if cid not in have:
                    dlc, dlc_src = dlc_for(bus, cid, owner)
                    messages.append(Message(frame_id=cid, name="OWNER_SEEN_%03X" % cid, length=dlc,
                                            signals=[], strict=False,
                                            comment="Seen on the owner CAN-IHS capture (RUNTIME); no "
                                            "definition; DLC: %s; transmitter: %s"
                                            % (dlc_src, OWNER_TX.get(cid, CANBOX_TX))))
            if 0x122 not in have:
                messages.append(Message(frame_id=0x122, name="OWNER_WAKE_122", length=8, signals=[],
                                        strict=False,
                                        comment="Owner test: 4402000000000000 every 100 ms wakes the radio (RUNTIME)"))
        db = Database(messages=messages, strict=False)
        fn = "gt6_jt_%s.dbc" % ("can_ihs" if bus == "BCAN" else "can_c")
        with open(os.path.join(a.out, fn), "w") as f:
            f.write(db.as_dbc_string())
        back = cantools.database.load_file(os.path.join(a.out, fn), strict=True)
        print(fn, "messages", len(back.messages), "signals", sum(len(x.signals) for x in back.messages),
              "DLC != 8:", " ".join("0x%X:%d" % (x.frame_id, x.length) for x in back.messages if x.length != 8))

    # Counts for re/can/can_sources.tsv.
    print("signals skipped (no DBCStartBit or ByteOrder):", len(skipped), "; ".join(skipped))
    print("duplicate signal names removed:", len(dups), "; ".join(dups))
    lost = []
    for setname, m, sigs in vp4r:
        key = (m["BusType"], m["MessageID"])
        if setname == "PNET" and chosen[key][0] == "VL55":
            vl55 = {x[0]["SignalName"] for x in chosen[key][2]}
            lost += ["%s.%s" % (m["MessageName"], x[0]["SignalName"]) for x in sigs if x[0]["SignalName"] not in vl55]
    print("PNET signals not in the DBC (VL55 replaces the message):", len(lost), "in",
          len({x.split(".")[0] for x in lost}), "messages:", " ".join(lost))


if __name__ == "__main__":
    main()
