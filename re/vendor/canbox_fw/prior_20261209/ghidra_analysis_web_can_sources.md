# Web CAN sources: FCA/Stellantis 11-bit IDs (JL/JT, Ram DT, Pacifica RU, CUSW, Giorgio)

Retrieval date: 2026-12-09. Tag convention: `[WEB Sn]` = a fact read from source Sn (the URL is in table 1). Bit notation in the DBC rows: `start|len@0+` = Motorola/big-endian start bit, `(scale,offset)`. "JL-IHS"/"JL-C" = the bus name that the source gives.

## 1. Sources

| # | URL | type | vehicles covered | bus | license | opened | notes |
|---|---|---|---|---|---|---|---|
| S1 | https://github.com/darksotmoon/jlcan (jl-ihs.dbc, jl-c.dbc) | DBC | Wrangler JL | IHS, C | none stated | Y (local copy) | Already known. This file cites it only for agreement/conflict. |
| S2 | https://docs.google.com/spreadsheets/d/16ypMADKinBBnH1pOY4-gMmVRjeR85fYplpV12aCHJC4 | spreadsheet | Wrangler JL (2018 3.6, 2020 2.0T, 2021 2.0T) | IHS, C | none stated | Y (local s.csv) | Already known. This file cites it only for agreement/conflict. |
| S3 | https://github.com/commaai/opendbc/blob/7ee5b97b6e8b6d456c2c257bf55ec481d99de42c/opendbc/dbc/generator/chrysler/_stellantis_common.dbc | DBC | Pacifica RU (base numbering); Ram DT/HD via S4 remap | C | MIT | Y | downloaded |
| S4 | https://github.com/commaai/opendbc/blob/7ee5b97b6e8b6d456c2c257bf55ec481d99de42c/opendbc/dbc/generator/chrysler/_stellantis_common_ram.py | code (ID remap) | Ram DT, Ram HD | C | MIT | Y | Maps the Pacifica IDs to the Ram DT IDs, for example 0x102->0x023, 0x108->0x025, 0x22F->0x09D, 0x2D0->0x2D0, 0x318->0x318 |
| S5 | https://github.com/commaai/opendbc/blob/7ee5b97b6e8b6d456c2c257bf55ec481d99de42c/opendbc/dbc/generator/chrysler/chrysler_pacifica_2017_hybrid.dbc | DBC | Pacifica RU 2017 hybrid | C | MIT | Y | downloaded |
| S6 | https://github.com/commaai/opendbc/blob/7ee5b97b6e8b6d456c2c257bf55ec481d99de42c/opendbc/dbc/chrysler_pacifica_2017_hybrid_private_fusion.dbc | DBC | Pacifica RU 2017 hybrid (radar/fusion private bus) | private | MIT | Y | downloaded |
| S7 | https://github.com/commaai/opendbc/blob/7ee5b97b6e8b6d456c2c257bf55ec481d99de42c/opendbc/dbc/chrysler_cusw.dbc | DBC | CUSW platform (Cherokee KL etc.) | C | MIT | Y | downloaded |
| S8 | https://github.com/commaai/opendbc/blob/7ee5b97b6e8b6d456c2c257bf55ec481d99de42c/opendbc/dbc/fca_giorgio.dbc | DBC | Alfa Romeo Giorgio | C | MIT | Y | downloaded |
| S9 | https://github.com/karlyamashita/common_libraries/blob/master/Vehicle%20Drivers/CHRYSLER_CAN_ID.h | code (header) | "CHRYSLER_V5 MSCAN (IHS)": Durango 2017, Charger 2016, Grand Cherokee 2017, Ram 2017, Chrysler 300 2015; V3: Grand Caravan 2017; V2 LSFTCAN: older | IHS (V5) | none stated | Y | Only IDs. No byte layouts. |
| S10 | https://github.com/karlyamashita/common_libraries/blob/master/Vehicle%20Drivers/CHRYSLER_Defines.h | code (header) | same as S9 | IHS | none stated | Y | SWC button codes, power-mode values, gear values |
| S11 | https://github.com/mdegans/jeep (src/events/*.rs) | code (Rust) | Wrangler JL / 4xe | IHS | MIT OR Apache-2.0 (Cargo.toml) | Y | Already known. The tables below give the extracted layouts. |
| S12 | https://github.com/rstellhorn/jeep-jl-powernet-scripts/blob/master/pycan.py | code (Python) | Wrangler JL | IHS (can0), C (can1) | none stated | Y | decode expressions |
| S13 | https://github.com/HMawali/2020-jeep-wrangler-decoder-test (WRANGLER_CAN_REFERENCE.md, CAN_CONTROL_FINDINGS.md, logs/*.csv) | code + doc + capture logs | Wrangler JL 2020 | IHS 125k (OBD 3/11), C 500k (OBD 6/14) | none stated | Y | This file uses the raw CSV logs for the ID presence on each bus. |
| S14 | http://web.archive.org/web/20261027113611/https://www.jlwranglerforums.com/forum/threads/jeep-hacking-can-c-can-ihs-uds-reverse-engineering.82139/page-3 | forum (archived) | Wrangler JL | IHS, C | n/a | Y | Post #45: an ID list, including the 328 frame format. |
| S15 | http://web.archive.org/web/20261027113613/https://www.jlwranglerforums.com/forum/threads/jeep-hacking-can-c-can-ihs-uds-reverse-engineering.82139/page-19 | forum (archived) | Wrangler JL | IHS, C | n/a | Y | post #278: 328 gatewayed IHS->C |
| S16 | http://web.archive.org/web/20261027113611/https://www.jlwranglerforums.com/forum/threads/jeep-hacking-can-c-can-ihs-uds-reverse-engineering.82139/page-15 | forum (archived) | Wrangler JL | IHS | n/a | Y | 2FA byte0/byte3 |
| S17 | http://web.archive.org/web/20261027113612/https://www.jlwranglerforums.com/forum/threads/jeep-hacking-can-c-can-ihs-uds-reverse-engineering.82139/page-5 | forum (archived) | Wrangler JL | IHS, C | n/a | Y | 32A, 1C0, 025 |
| S18 | http://web.archive.org/web/20261027113611/https://www.jlwranglerforums.com/forum/threads/jeep-hacking-can-c-can-ihs-uds-reverse-engineering.82139/page-10 | forum (archived) | Wrangler JL | C | n/a | Y | 371 values (pages 13-15 also repeat them) |
| S19 | http://web.archive.org/web/20261027113611/https://www.jlwranglerforums.com/forum/threads/jeep-hacking-can-c-can-ihs-uds-reverse-engineering.82139/page-2 | forum (archived) | Wrangler JL | IHS | n/a | Y | 24E/252, 322/340 |
| S20 | http://web.archive.org/web/20261027113611/https://www.jlwranglerforums.com/forum/threads/jeep-hacking-can-c-can-ihs-uds-reverse-engineering.82139/page-18 | forum (archived) | Wrangler JL | IHS | n/a | Y | 1C0 payloads; 328 transmit script; 273 cansend |
| S21 | http://web.archive.org/web/20261027113611/https://www.jlwranglerforums.com/forum/threads/jeep-hacking-can-c-can-ihs-uds-reverse-engineering.82139/page-13 | forum (archived) | Wrangler JL | IHS | n/a | Y | 122: the first two bytes $4401 = remote start. 232: the script reads byte1 as a temperature. |
| S22 | https://github.com/creajoko/jeep-can-bus/blob/master/project/arduino/jeep-can-bus/jeep-can-bus-messages.h | code (Arduino) | older Chrysler/Jeep CAN-B (pre-2011 interior bus) | CAN-B | none stated | Y | Quotes the canhack.org rtgree01 list. |
| S23 | https://github.com/latonita/jeep-canbus (JEEP-WH-CRD-CAN-ID-byte-map.md, jeep-wk-wh-crd.dbc) | DBC + doc | Grand Cherokee WK/WH 3.0 CRD | CAN-B 83.333k | MIT | Y | downloaded DBC |
| S24 | https://www.engr.colostate.edu/~jdaily/tucrrc/DodgeCAN.html | doc | "newer Dodge Ram pickup" (year not stated) | C 500k | none stated | Y | An ID list with rates. No names. |
| S25 | http://web.archive.org/web/20191004050734/http://opengarages.org:80/index.php/Dodge_CAN_ID | wiki (archived) | same data as S24 | C | CC BY-SA | Y | The table is identical to the S24 table. |
| S26 | https://www.jlwranglerforums.com/forum/attachments/jl_wrangler_can_bus_reference_v2-pdf.1076091/ | doc (PDF) | Wrangler JL/JT | IHS, C | unknown | N (HTTP 403, no archive) | This file does not use the content. |
| S27 | https://www.jeepgladiatorforum.com/forum/threads/new-tools-for-can-bus-hackers-io-by-identifier-read-by-identifier-python-scripts.68127/ | forum | Gladiator JT | - | n/a | N (HTTP 403) | This file does not use the content. |
| S28 | https://medium.com/@fmntf/fiat-infotainment-can-messages-67591a22ed2f | blog | Fiat | - | n/a | N (HTTP 403) | This file does not use the content. |
| S29 | https://github.com/iDoka/awesome-automotive-can-id | index | - | - | - | Y | Chrysler/Dodge/Jeep entries = S9, S23, S25, BiggRanger (2006 WK/2010 JK, not opened), SvetlAl GC 2017 (opened: only 0x11C/0x271) |
| - | HiWorld / Raise / RZC / Simple Soft / Keleo / PAC / Maestro / Axxess / Metra / Crux / Linkswell | vendor doc | - | - | - | searched | The search found no public document that lists FCA CAN IDs. |

## 2. Per-ID table

### Bus A (target list: received, presumed IHS 125k)

| ID | bus (per sources) | names/meanings found | signal layout found | sources | agreement/conflict |
|---|---|---|---|---|---|
| 122 | JL-IHS [WEB S2,S13]; Giorgio C [WEB S8] | POWER_MODE (V5 IHS) [WEB S9]; ignition status [WEB S11,S2]; Giorgio: EPS_3 [WEB S8] | S10: power mode OFF 0x00, ACC 0x03, IGN 0x04, CRANK 0x15, mask 0x1F (byte not stated) [WEB S10]. S11: 4-byte BE word 0x00000000/0x00010000 off, 0x03010000/0x03020000 kill, 0x05020000/0x15020000 acc, 0x44010000 remote run, 0x44020000 normal run, 0x45010000 start cmd, 0x5D010000 cranking [WEB S11]. S21: bytes0-1 = $4401 remote started [WEB S21]. Giorgio: EPS_TORQUE 7\|12 (1,-2048), COUNTER 19\|4, CHECKSUM 31\|8 [WEB S8] | S8,S9,S10,S11,S2,S13,S21 URLs above | Conflict: 0x15 = CRANK [WEB S10] vs 0x15020000 = acc [WEB S11]. The Giorgio meaning is a different platform/bus. |
| 1C0 | JL-IHS and JL-C [WEB S13,S17]; old Ram C [WEB S24] | remote-control commands (app, keyfob, keyless) [WEB S17,S2]; jl-ihs.dbc "Constant" DLC 1 [WEB S1] | byte0: 00 idle, 21 fob lock, 23 fob unlock1, 24 unlock2, 2E panic, 43 keyless entry, 69 fob remote start, 6A cancel start, 81 app lock, 83 app unlock [WEB S11]. Full frames 1C0#210000900000 lock, #230000900000, #240000900000, #000000800000 idle (6 bytes) [WEB S20]. Old Ram: DLC 6, 5 Hz, no meaning [WEB S24] | S1,S2,S11,S13,S17,S20,S24 | Conflict: DLC 1 [WEB S1] vs 6 bytes [WEB S20,S24] |
| 22D | JL-IHS [WEB S13,S2]; also in JL-C log [WEB S13] | SWC_ID "basic audio controls"; "Dodge Ram SWC ID is 0x318" [WEB S9]; Chrysler 300 2015 SWC 0x22D [WEB S9]; steering-wheel audio buttons [WEB S2,S14] | 22d#00.00.00.??.??: 10 00 left, 00 01 right, 40 00 down, 00 04 up (bytes 3-4) [WEB S14]. S10 SWC codes: release 0x00, L-up 0x10, L-down 0x20, L-mid 0x40, R-up 0x04, R-down 0x08, R-mid 0x01 (byte not stated) [WEB S10] | S2,S9,S10,S13,S14 | The S14 and S10 code sets are different (0x40 = down [S14] vs L-middle [S10]). S10 is for 2015-2017 V5 vehicles. |
| 232 | JL-IHS [WEB S13] | trans temp (jl-ihs.dbc "TransTemp") [WEB S1]; axle distance / unknown temp [WEB S2] | TransTemp 15\|8 (1,-40) = byte1 [WEB S1]; script reads byte1 as temp [WEB S21] | S1,S2,S13,S21 | The sources agree on byte1 = temperature. |
| 24E | JL-IHS [WEB S13,S19] | front axle road feedback / force [WEB S11,S2,S19] | 6 channels rotational + two-axis on front/rear axles (no byte map) [WEB S19]; raw only [WEB S11] | S2,S11,S13,S19 | The sources agree. |
| 252 | JL-IHS [WEB S13,S19] | rear axle road feedback / force [WEB S11,S2,S19] | as 24E [WEB S11,S19] | S2,S11,S13,S19 | The sources agree. No source documents 252 as a radio/head-unit transmit. |
| 2C2 | JL-IHS [WEB S2,S13]; JL-C constant [WEB S2]; Pacifica private [WEB S6] | aux battery voltage [WEB S1,S11,S12]; Pacifica fusion: c_1 radar track [WEB S6] | byte2 = volts: x0.1 [WEB S1], /10 [WEB S12], /100 in the code (the doc comment says 1/10) [WEB S11]; bytes0-1 /100 (unnamed) [WEB S12]. S6: LAT_DIST 18\|11 (0.005,-1000) m, LONG_DIST 34\|11 (0.073,0) m, COUNTER 55\|4, CHECKSUM 63\|8 | S1,S2,S6,S11,S12,S13 | Conflict: byte2 scale 0.1 [S1,S12] vs 0.01 [S11 code] |
| 2D0 | JL-IHS and JL-C (present in logs) [WEB S13]; Pacifica/Ram DT C [WEB S3,S4] | BSM_1 blind-spot status [WEB S3]; Pacifica fusion c_8 radar track [WEB S6] | S3: DLC 6, LEFT_STATUS 2\|1, RIGHT_STATUS 5\|1; ID unchanged in Ram DT remap [WEB S4]. S6: as 2C2 c_1 layout | S3,S4,S6,S13 | S3 and S6 are different buses (public C vs private radar). The ID is not in S1/S2. |
| 2F0 | - | none | none | - | no documentation found |
| 2F2 | JL-C [WEB S2,S12,S13] (the target list says bus A) | fuel economy / unknown [WEB S2] | bytes6-7 /10 [WEB S12,S2]; UnknownSig448 55\|16 [WEB S1] | S1,S2,S12,S13 | The sources agree on bytes6-7. Public sources put the ID on C, not IHS. |
| 2F8 | JL-IHS [WEB S2,S13] | unknown constant $00FFF00000002800 [WEB S2] | none | S2,S13 | - |
| 2FA | JL-IHS [WEB S2,S13]; CUSW C [WEB S7]; Giorgio [WEB S8] | DIMMER_DOOR_PARKING_BRAKE (V5 IHS); Chrysler 300: "dimmer 0x2fa, doors are 0x2fa" [WEB S9]; lights/locks/doors [WEB S2]; CUSW: CRUISE_BUTTONS [WEB S7]; Giorgio: NEW_MSG_2FA [WEB S8] | byte0 door bitmask 0x01 drv,0x02 pass,0x04 RL,0x08 RR,0x20 gate [WEB S2]; byte0 bit0 driver door [WEB S13]; byte0 doors, byte3 power locks [WEB S16]; byte1 parking lights 0/1 [WEB S11]; byte2 dimmer [WEB S11,S2]. CUSW: DLC 3, ACC_Cancel 0, Distance_Dec 1, Accel 2, Decel 3, Resume 4, Cruise_OnOff 6, ACC_OnOff 7, Distance_Inc 8, COUNTER 15\|4, CHECKSUM 23\|8 [WEB S7]. Giorgio: NEW_SIGNAL_1 7\|8, DLC 3 [WEB S8] | S2,S7,S8,S9,S11,S13,S16 | The JL/V5 sources agree (doors/dimmer). The CUSW/Giorgio meaning is different (other platforms). |
| 30A | JL-IHS [WEB S2,S13] | temperatures [WEB S1,S2] | byte3 - 40 = °C [WEB S12]; Temperatures1 7\|16 [WEB S1] | S1,S2,S12,S13 | S1 16-bit at byte0 vs S12 byte3 |
| 30E | JL-IHS [WEB S13] | climate panel display frame [WEB S13]; unknown bitmap [WEB S2] | template XX EE YY ZZ 07 FF 07 FF, 1000 ms; byte0 bit4 (0x10) recirc, byte0 bit2 (0x04) sync, byte2 bit0 (0x01) AC [WEB S13] | S2,S13 | extends S2 |
| 318 | JL-IHS and JL-C [WEB S2,S13]; Pacifica/Ram DT C [WEB S3,S4] | STEERING_LEVERS [WEB S3]; SWC_TURN_SIGNAL, "SWC BT/VR/Answer in Dodge Ram" [WEB S9]; steering wheel controls [WEB S2,S11] | S3: TURN_SIGNALS 0\|2@1+, HIGH_BEAM_PRESSED 2\|1. S13: byte0 bit0 left, bit1 right (status, not injectable). S14: 01 left, 02 right, 08 momentary high beam, 04 hold high beam, 10 wipers momentary. S11: buttons in bytes3-4 (u16 BE) | S2,S3,S4,S9,S11,S13,S14 | The sources agree on byte0 bits0-1 = turn. High beam: bit2 (0x04) = "pressed" [S3] vs 0x04 = hold, 0x08 = momentary [S14] |
| 31E | JL-IHS [WEB S2,S13] | unknown constant, DLC 6, byte0 00..03 cycling [WEB S2] | none | S2,S13 | - |
| 322 | JL-IHS [WEB S2,S13,S19] | RPM + speed (RPM_SPEED_ID) [WEB S9,S11,S1,S2] | bytes0-1 RPM (0xFFFF = engine off) [WEB S11,S12]; bytes2-3 speed /200 = mph [WEB S11,S12,S21]; jl-ihs.dbc: Rpm 7\|16, Speed 23\|16 (0.05,0) [WEB S1] | S1,S2,S9,S11,S12,S13,S19,S21 | Conflict: speed scale 0.005 mph [S11,S12] vs 0.05 (unit unstated) [S1] |
| 32A | JL-IHS [WEB S2,S13,S17] | units of measure (temp, economy, pressure, distance, speed) [WEB S17,S2] | last 2 bytes: $0810 metric default, $D82B US imperial default [WEB S2]; no bit map [WEB S1] | S1,S2,S13,S17 | The sources agree. |
| 332 | JL-IHS [WEB S1,S2,S13]; JL-C [WEB S1] | BRAKE_GEAR_INFO (V5) [WEB S9]; HVAC fan status / outside temp [WEB S2]; fan speed in 6th byte [WEB S14]; jl-ihs.dbc TransmissionPosition, jl-c.dbc "Constant" [WEB S1] | byte4 - 40 temp [WEB S12]; byte5 fan speed [WEB S14]; TransmissionPositionSig219 15\|8 [WEB S1] | S1,S2,S9,S12,S13,S14 | Conflict: brake/gear [S9], transmission position [S1], HVAC/temp [S2,S12,S14] |
| 339 | JL-IHS and JL-C (logs) [WEB S13]; Pacifica C [WEB S5] | Pacifica: AUDIBLE_BEEP_339 [WEB S5]; Cherokee KL: DOOR_STATUS_JEEP_CHEROKEE [WEB S9]; JL: unknown constant $F0F0 [WEB S2] | S5: DLC 2, BEEP_339 7\|16; comment "sent every 0.5s. 0050 is no beep. To beep send 4355 or 4155. Used by ParkSense warning." [WEB S5] | S2,S5,S9,S13 | Three different meanings on three platforms. |
| 340 | JL-IHS [WEB S2,S13,S19]; Pacifica C [WEB S5] | VEHICLE_SPEED (V5, "or 0x322?") [WEB S9]; adjusted speed / gear [WEB S2]; GearSpeed [WEB S1]; Pacifica UNKNOWN_340 [WEB S5] | byte7 = integer mph [WEB S11]; Pacifica SPEED_DIGITAL 63\|8 mph (= byte7) [WEB S5]; gear byte2 [WEB S1,S2] | S1,S2,S5,S9,S11,S13,S19 | The sources agree: byte7 = speed in mph [S5,S11]; byte2 = gear [S1,S2]. |
| 34A | - | none | none | - | no documentation found |
| 34E | JL-IHS [WEB S2,S13] | "unknown remote start?"; bytes 4-5 change at the remote-start-to-run handover [WEB S2] | none | S2,S13 | - |
| 371 | JL-C [WEB S1,S2,S13,S18] (the target list says bus A) | sway bar status [WEB S1,S2,S18] | 51 02.. unlock in progress, 70 01.. unlocked, 42 02.. lock in progress, 61 00.. locked, all-zero 1 s poll [WEB S18]; SwayBarLocked 0\|1, Position 7\|4, Disconnected 8\|1, InProgress 9\|1 [WEB S1] | S1,S2,S13,S18 | Public sources put the ID on C, not IHS. |
| 37A | - | none | none | - | no documentation found |
| 38F | - | none | none | - | no documentation found |
| 398 | JL-IHS [WEB S2,S13] | unknown constant $00000080003C0000 [WEB S2] | none | S2,S13 | - |
| 3B2 | JL-IHS [WEB S2,S13] | LIGHTING_STATUS (V5) [WEB S9]; unknown temp byte2 [WEB S2] | byte2 - 40 temperature [WEB S12] | S2,S9,S12,S13 | The names are different (lighting status [S9] vs temp [S2,S12]). |
| 3C9 | JL-IHS and JL-C [WEB S2,S13] | unknown [WEB S2] | DLC 4 on C [WEB S2] | S2,S13 | - |
| 3DE | JL-IHS [WEB S2,S13] | unknown constant (BODY) e.g. $2E0000000361C102 / $3E0000000361D102 [WEB S2] | none | S2,S13 | - |
| 401 | JL-IHS and JL-C [WEB S2,S13] | CAN bus controller / network management; the last byte alternates 00/01 [WEB S2]; "shutdown involved 401 402" [WEB S14] | bytes4-5 wake reason: 01 03 plug, 01 04 unplug, 0C 06 hood open, 0C 07 hood close [WEB S11] | S2,S11,S13,S14 | The sources agree. |
| 412 | - | none | none | - | no documentation found |
| 43E | JL-IHS [WEB S2,S13] | CAN bus controller, 0.52-0.56 s [WEB S2]; AMPLIFIER_SOH (V2 LSFTCAN, older) [WEB S9] | none | S2,S9,S13 | The S9 entry is an older-generation bus. |
| 7FF | - | none (no source lists 7FF as a message) | none | - | no documentation found |

### Bus B (target list: received, presumed C 500k)

| ID | bus (per sources) | names/meanings found | signal layout found | sources | agreement/conflict |
|---|---|---|---|---|---|
| 025 | JL-C [WEB S2,S13]; Ram DT C [WEB S4] | Ram DT: ECM_1 (= Pacifica 0x108 remapped) [WEB S3,S4]; engine RPM [WEB S1,S13]; "mass air flow?" [WEB S2] | S3/S4: ENGINE_RPM 7\|16, ENGINE_TORQUE 20\|13 (0.25,-500) Nm, EXPECTED_ENGINE_TORQUE 36\|13 (0.25,-500) Nm, COUNTER 55\|4, CHECKSUM 63\|8. S13: bytes0-1 BE rpm, 100 Hz, matches OBD PID 0C. S1: Rpm 7\|16 | S1,S2,S3,S4,S13,S17 | The sources agree: RPM = bytes0-1 [S1,S3/S4,S13]. This conflicts with S2 "MAF?". |
| 09D | JL-C [WEB S2,S13]; Ram DT C [WEB S4] | Ram DT: ECM_5 (= Pacifica 0x22F remapped) [WEB S3,S4]; accelerator position [WEB S2,S13,S14] | S3: Accelerator_Position 0\|8@1+ (0.4,0) %, COUNTER 55\|4, CHECKSUM 63\|8. S13: byte0 (doc 1 "raw ~0-100"; doc 2 "~0-255 -> 0-100 %"); mirrored in 0x07B byte2 | S2,S3,S4,S13,S14 | The sources agree: byte0 = pedal. Scale: 0.4 % [S3] vs unconfirmed [S13]. |
| 102 | Pacifica C [WEB S3] | STEERING (Pacifica numbering; Ram DT uses 0x023) [WEB S3,S4] | STEERING_ANGLE 5\|14 (0.5,-2048) deg, STEERING_RATE 21\|14 (0.5,-2048) deg/s, STEERING_ANGLE_HP 48\|4@1+ (0.1,-0.4), COUNTER 55\|4, CHECKSUM 63\|8 [WEB S3] | S3,S4 | Not present in the JL logs/DBC [S1,S13]. The JL steering ID is 0x023 [WEB S14]. |
| 108 | Pacifica C [WEB S3] | ECM_1 (Pacifica numbering; Ram DT uses 0x025) [WEB S3,S4] | Same as the 025 row (S3) | S3,S4 | Not present in the JL logs/DBC [S1,S13]. |
| 13D | JL-C [WEB S2,S12,S13] | engine oil temp / pressure [WEB S2,S12] | byte2 x4 = kPa (x0.145038 -> psi) oil pressure; byte3 - 40 = °C oil temp [WEB S12,S2]; Temperature 31\|8 [WEB S1] | S1,S2,S12,S13 | The sources agree. |
| 147 | - | none | none | - | no documentation found |
| 180 | - | none | none | - | no documentation found |
| 1F6 | JL-C [WEB S13]; CUSW C [WEB S7]; Giorgio C [WEB S8] | CUSW: LKAS_COMMAND [WEB S7]; Giorgio: LKA_COMMAND [WEB S8]; JL: "Constant" [WEB S1] | CUSW: DLC 4, STEERING_TORQUE 7\|11 (1,-1024), LKAS_CONTROL_BIT 12\|1, COUNTER 19\|4, CHECKSUM 31\|8 [WEB S7]. Giorgio: DLC 8, LKA_TORQUE 7\|11 (1,-1024), LKA_ACTIVE 11\|1, COUNTER 51\|4, CHECKSUM 63\|8 [WEB S8] | S1,S7,S8,S13 | No JL-specific meaning. The CUSW/Giorgio layouts are different from each other. |
| 1F9 | JL-C [WEB S2] | 4xe battery / power [WEB S2] | b0 power mid-center; b1 combined loads; b2 starter/generator; b3 HVAC; b4 battery %; b5 low-res; b7 gas engine [WEB S2] | S2 | Single source. |
| 22F | JL-IHS [WEB S2,S13] (the target list says bus B); Pacifica C [WEB S3] | JL: vehicle status (may require remote start), DLC 1 [WEB S2]; IgnOrRunStatus [WEB S1]; Pacifica: ECM_5 accelerator (Ram DT moves it to 0x09D) [WEB S3,S4] | Pacifica: Accelerator_Position 0\|8@1+ (0.4,0) % [WEB S3] | S1,S2,S3,S4,S13 | Conflict by platform: JL IHS 1-byte status vs Pacifica C pedal. |
| 277 | JL-C [WEB S2,S12,S13] | 4x4 / transfer case status, axle disconnect [WEB S2,S12,S1] | byte0: 00 2HI, 10 4HI, 20 N, 40 4LO, 80 SHIFT; byte1 = 02 -> N [WEB S12]; TransferCasePosition 7\|4, Neutral 1\|1, FrontAxleConnected 22\|1 [WEB S1] | S1,S2,S12,S13 | The sources agree. |
| 27D | - | none | none | - | no documentation found |
| 2A0 | Pacifica private [WEB S6] | NEW_MSG_5 (unnamed) [WEB S6] | NEW_SIGNAL_1 9\|10, NEW_SIGNAL_2 45\|10 [WEB S6] | S6 | Single source, unnamed, Pacifica radar bus. |
| 2E1 | Grand Caravan 2017 MSCAN (V3) [WEB S9] | LIGHT_STATUS_SWITCH_ID "turn signals" [WEB S9] | none | S9 | Single source, different platform. |
| 30F | JL-IHS [WEB S2,S13] (the target list says bus B) | RADIO_AUDIO_STATUS (V5 IHS) [WEB S9]; radio amplifier volume/EQ [WEB S2] | byte7: speed-adjusted volume 00 off, 02 L1, 04 L2, 06 L3 [WEB S2] | S2,S9,S13 | The sources agree (radio/amp audio status). |
| 33A | JL-IHS [WEB S2,S12,S13] (the target list says bus B); Pacifica C [WEB S5] | JL: cabin temperature [WEB S1,S2,S11,S12]; Pacifica: AUTO_PARK_SIGNALS_3 [WEB S5] | bytes0-1 BE /100 - 40 = °C [WEB S11,S12]; Interior_Temp 7\|16 (0.01,-40) [WEB S1]. Pacifica: AUTO_PARK_HAS_CONTROL_3 1\|1, HUMAN_HAS_CONTROL 2\|1, AUTO_PARK_GEAR_1 27\|4, _2 35\|4, _3 51\|4 [WEB S5] | S1,S2,S5,S11,S12,S13 | The JL sources agree. The Pacifica meaning is different. |

### Transmitted by head unit on bus A (the IDs of the WEB search target list; the firmware TX list is in can_tx_hw.md §2)

| ID | bus (per sources) | names/meanings found | signal layout found | sources | agreement/conflict |
|---|---|---|---|---|---|
| 3A0 | JL-IHS [WEB S2]; not in S13 logs | JL: "UNKNOWN UCONNECT VIEW?" [WEB S2]; V2 LSFTCAN (older): SWC_ID [WEB S9]; older CAN-B: steering-wheel radio controls [WEB S22]; WK/WH CAN-B: static 2-byte heartbeat [WEB S23] | JL: byte4 active camera view 00 none, 08 rear camera, 18 cargo camera [WEB S2]. Older CAN-B: byte0 bit0 note, bit1 vol+, bit2 vol-, bit3 up, bit4 down, bit5 right [WEB S22]; WK/WH: 2 bytes `00 00`, 500 ms [WEB S23] | S2,S9,S22,S23 | Conflict by generation: camera view (JL IHS) vs SWC (older LSFTCAN/CAN-B) vs heartbeat (WK/WH) |
| 243 | JL-IHS [WEB S2,S13] | unknown constant $000000000000 (Wrangler 1 only) [WEB S2]; "Empty" DLC 6 [WEB S1] | none | S1,S2,S13 | The sources agree (DLC 6, zero). |
| 273 | JL-IHS [WEB S2,S13] | VOLUME_TUNE_KNOB (V5) [WEB S9]; AC fan & tuner up/down buttons [WEB S2]; Knobs [WEB S11] | 64-bit BE: 0x00000A0000000000 fan down, 0x0000050000000000 fan up, 0x0000090000000000 fan up [WEB S11]; cansend 273#0000050000000000 up / 273#00000A0000000000 down [WEB S20]; jl-ihs.dbc "Empty" DLC 6 [WEB S1] | S1,S2,S9,S11,S13,S20 | Conflict: DLC 6 [S1] vs 8-byte frames [S11,S20] |
| 12B | JL-IHS 1 byte; JL-C 8 bytes [WEB S2] | RAP_ID (retained accessory power, V5) [WEB S9]; IHS unknown bitmap / C unknown temp byte3 [WEB S2]; IgnOrEngineRunStatus DLC 1 [WEB S1] | IHS frame `12B#06` observed [WEB S14] | S1,S2,S9,S13,S14 | Consistent. Only S9 gives the RAP name. |
| 252 | JL-IHS [WEB S13] | rear axle road feedback (see bus A row) [WEB S11,S2] | see bus A row | S2,S11,S13 | No public source documents 252 as a head-unit transmit. Firmware: 0x252 is a CAN1 RX ID; the TX function for 0x252 (job 0x0F) has no enqueue site (can_tx_hw.md §2), so 0x252 is not a TX ID. |
| 328 | JL-IHS and JL-C [WEB S2,S13]; old Ram C [WEB S24] | EVIC music info: input source / artist / title [WEB S14,S2,S1]; Uconnect display text UTF-16, burst at key-on [WEB S13]; old Ram: unnamed, DLC 8, 37 Hz [WEB S24] | byte0 high nibble = frames remaining in line (count down to 0); byte1 = 0x40 flag on first frame of a line + line code (1 = radio input name, 2 = artist, 3 = song title); bytes2-7 = 3 UTF-16BE chars (00 xx); all-zero frame = end of message; always 8 bytes, pad 00 [WEB S14]. Transmit script: `328#<line>0.<4 on first frame else 0><function>...` then `328#00.00.00.00.00.00.00.00` [WEB S20]. DBC: MusicInfoLineNum 7\|4, MusicInfoNewLine 14\|1, MusicInfoType 9\|2, MusicInfoText 23\|48 [WEB S1]. Another module repeats the frame from IHS onto C; the cluster accepts either bus [WEB S15] | S1,S2,S13,S14,S15,S20,S24 | The JL sources agree. S24 (older Ram, C, 37 Hz) is a different message. |

IDs with "no documentation found" in the tables above: the search used S1-S29, GitHub code/repo search, and web search.

Additional: 2E1 and 2A0 have one non-JL source each (S9 Grand Caravan V3; S6 Pacifica radar bus, unnamed). 102/108 have documentation only in Pacifica numbering (S3). They were not seen on JL CAN-C [WEB S1,S13].

Coverage: 46 of 55 unique listed IDs (252 is in both the RX bus A list and the TX list) have one or more public sources.

## 3. ID presence in published JL captures [WEB S13]

| bus (S13 log file) | target IDs present |
|---|---|
| IHS 125k (logs/wrangler_ihs_*.csv, keyon) | 122 1C0 22D 232 24E 252 2C2 2D0 2F8 2FA 30A 30E 318 31E 322 32A 332 339 340 34E 398 3B2 3C9 3DE 401 43E 22F 30F 33A 243 273 12B 328 |
| C 500k (logs/wrangler_can_500k.csv) | 1C0 22D 2C2 2D0 2F2 318 332 339 371 3C9 401 025 09D 13D 1F6 277 12B |
| absent from all S13 logs | 2F0 34A 37A 38F 412 7FF 102 108 147 180 1F9 27D 2A0 2E1 3A0 |

## 4. Downloaded files

`P/third_party/web_dbc/` (MIT only; the URL + SHA-256 are in SOURCES.tsv): chrysler_cusw.dbc, chrysler_pacifica_2017_hybrid_private_fusion.dbc, fca_giorgio.dbc, _stellantis_common.dbc, chrysler_pacifica_2017_hybrid.dbc, chrysler_ram_dt.dbc, chrysler_ram_hd.dbc, _stellantis_common_ram.py, jeep-wk-wh-crd.dbc. Not downloaded (no license stated): S1, S9, S10, S12, S13. S11 is code, not DBC/CSV.
