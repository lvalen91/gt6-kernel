# CAN MCU firmware 603G20240818 — inbound UART commands (head-unit MCU -> CAN MCU)

Sources: the Ghidra 12.2 decompile (ghidra/fn/*.c), the r2 disassembly of simplecanupdate_dec_minus1.bin (base 0x08001000), and a Unicorn emulation of the firmware code (marked "emu"). Emulation harness: the full image is mapped and the RAM is zeroed. FUN_08002754 initialised the CAN templates. The harness intercepts CAN_Transmit 0x0800259a and uart_send_packet 0x08009da0. The real dispatchers drain the event queues. An Android cross-reference marked [static APK] = the jadx output of the Canbus app (com.szchoiceway.siyi.FragmentJeep*.java). Runtime-verified at the SoC side (49093 inbound frames, ../../../../captures/aucar_runtime/field_20261210_can_protocol/SUMMARY.md "Inbound frame counts"): the 2E frame, the CS, the LEN, the 0x30 version reply, and the 0x17 reply to 0x84. Other items are not runtime-verified.

Notation: Pn = payload byte n (Pn is at RAM 0x20001022+n). "CAN ev N" = the event N, posted to queue 0 (CAN TX). "UART ev N" = the event N, posted to queue 1 (UART TX). This file shows the CAN data bytes as d0..d7.

## 1. Receive path

| Step | Function @addr | Behaviour | Evidence |
|---|---|---|---|
| Byte RX | USART1_rx_tx_isr @0x08006124 (RXNE, flag 0x20) | state u8 @0x2000002c. The ISR does not store the 0x2E byte. state 0: waits for 0x2E; state 1: stores CMD at slot+0; state 2: accepts LEN only if 1 <= LEN <= 0x7E, else goes back to state 0; state 3: stores LEN+1 bytes (payload + CS) at slot+2.. | decomp |
| Slots | uart_buf: write idx 0x20000b0c, read idx 0x20000b0d, slots at 0x20000b10 + n*0x82, n=0..7 | Slot layout: [0]=CMD [1]=LEN [2..LEN+1]=payload [LEN+2]=CS; byte idx @0x20000b0f, end idx @0x20000b0e (=LEN+3). The ISR reads DR to clear the ORE/IDLE flags (SR bits 0x08, 0x10). The write idx increments after each complete frame. There is no full check. With 8 unread frames, the ring shows as empty (the frames are lost). | decomp |
| Dequeue | FUN_080062a4 @0x080062a4 | Copies CMD, LEN, and LEN+1 bytes (payload+CS) of slot[read] to 0x20001020 | decomp |
| Validate + dispatch | FUN_08003900 @0x08003900 | One frame for each call. FUN_080066f0 @0x080066f0: sum(bytes 0x20001020..+LEN+1) ^ 0xFF must equal CS. Then a linear search of UART_CMD_TABLE (11 entries) on CMD. The handler gets no arguments (it reads 0x20001020..). | decomp |
| Failure | FUN_08003900 | Bad CS or unknown CMD: the function discards the frame and sends no reply. | decomp |
| ACK | none | There is no generic ACK/NAK. A reply occurs only where the data for the command lists a reply. | decomp, emu |
| Scheduling | FUN_08004d88 @0x08004d88 | FUN_08004f50(0x08003901, 0, 0x0F): the consumer task period is 0x0F scheduler ticks; SysTick = clock/1000 (FUN_08005d58(1000) @0x08004fa8) | decomp |
| Buffer reuse | 0x20001020 | The firmware does not clear this buffer between frames. A handler that reads beyond LEN reads stale bytes. | decomp |

## 2. Dispatch table UART_CMD_TABLE @0x0800c050 (11 x {u32 cmd, u32 handler}; order in the binary: 81, 82, C0, C6, C7, 84, 85, C9, CB, 90, E0)

| CMD | Handler | Summary | CAN output | UART reply |
|---|---|---|---|---|
| 0x81 | UARTcmd_81 @0x0800ad14 | UART ev 0x13 | none | 0x30 version (16 B) |
| 0x82 | UARTcmd_82 @0x08009e18 | key/button code -> FUN_080016c8 | 0x342/0x302/0x273 (mode 0) or 0x2D3/0x302 + state for 0x273 (mode 1) | 0x30 version; 0x21 in mode 1 / keys 6,7 |
| 0x84 | UARTcmd_84 @0x08009e58 | amplifier settings item/value | periodic 0x30F | 0x17 (8 B) |
| 0x85 | UARTcmd_85 @0x08009f60 | two u16 values + enable | 0x243 | none |
| 0x90 | UARTcmd_90 @0x0800ad3c | calls UARTcmd_81 | none | 0x30 version |
| 0xC0 | UARTcmd_C0 @0x0800ad4c | audio source / tuner frequency | periodic 0x317 + 0x328 text | none |
| 0xC6 | UARTcmd_C6 @0x08009fc8 | vehicle settings item/value | 0x314 (x4) / 0x302 | 0x40 (+0x21) for some items |
| 0xC7 | UARTcmd_C7 @0x0800ae14 | date/time fields | periodic 0x350 | none |
| 0xC9 | UARTcmd_C9 @0x0800ac60 | 8-step value; CAN 0x322 gates it | periodic 0x35C | none |
| 0xCB | UARTcmd_CB @0x0800ad24 | key code -> FUN_08001f18 | 0x342 | none |
| 0xE0 | UARTcmd_E0 @0x0800ad44 | firmware update -> FUN_08005a24 | none | 0xE1 (1 B) |

[static APK] Senders found in the Canbus app (line numbers of the jadx copy of the unit Canbus 1.0_20250108; the Canbus that ran during the capture is 1.0_20251205, decompile ../../../update13-2/extract/product/decompiled/Canbus/Jeep/SPJeepCan.java, for example sendTouchPosSimpleCmd :5509, sendQToCan :5622, sendSysRTCTimerToBGDAQIECan :5583): 0xC6 (FragmentJeep*.sendCarSetInfo / byte arrays), 0x84 (FragmentJeep.SendXPAmpToCan, used by FragmentJeepAudio). Senders in the Canbus app (/Volumes/stuff/cache/gt6/jadx_canbus/sources/com/szchoiceway/canbus/Jeep/SPJeepCan.java): 0x81 (:577, :5563), 0x82 (:5564, EventUtils.CMD_DISC_AUTO_IN = -126), 0x85 (sendTouchPosSimpleCmd :5441), 0x90 (sendQToCan :5554), 0xC0 (SendModeInfo :1901; :1950, :2056), 0xC7 (sendSysRTCTimerToBGDAQIECan :5515, EventUtils.MCU_KEY_WAKE_UP = -57), 0xC9 (:805), 0xCB (:903, :1692). Observed at runtime: 0x81, 0x82, 0x84, 0x85, 0x90, 0xC6, 0xC7, 0xC9 (captures/aucar_runtime/field_20261210_can_protocol/SUMMARY.md 'Outbound commands'). Sender of 0xE0 in SPJeepCan.java: none found. The head-unit sender is UNKNOWN.
The SoC-side framing (SendCmdLstToCanbus, 0D 08 / 30 prefix, checksums) is in ../../../../captures/aucar_runtime/field_20261210_can_protocol/SUMMARY.md "Frame / checksum (SoC side)". Re-framing by the head-unit MCU is UNKNOWN.

## 3. Event infrastructure used by the handlers

| Item | Function @addr | Detail |
|---|---|---|
| Post (de-dup) | FUN_08005140 @0x08005140 (queue, ev, arg16) | does not post if an identical (ev,arg) is already in the queue |
| Post (no de-dup) | FUN_08005238 @0x08005238 | always appends; the ring has 40 entries; if the ring is full, the event is dropped |
| Queue base | 0x200007e4 + q*0xA2 | q0 = CAN TX, q1 = UART TX |
| CAN TX dispatcher | FUN_080026c0 @0x080026c0, table 0x0800c35c (26) | runs only if 0x20000030 == 3 (CAN running, FUN_08002f54) and 0x20001358 < 5001 (ignition-off tick counter, FUN_080030d0); if not, the events stay in the queue; one event for each call, period 0x0F |
| UART TX dispatcher | FUN_08003950 @0x08003950, table 0x0800c0a8 (21) | one event for each call, period 0x23 |
| Periodic CAN events | FUN_08002708 @0x08002708 (from FUN_08005dc8, period 1), reloads set in FUN_08002754 @0x08002754 | ev1 1500, ev4 1000, ev5 100, ev6 1000, ev7 1000, ev8 1000, ev0xB 1000, ev0xC 1000, ev0xD 1000, ev0x11 1000, ev0x18 1000, ev0x19 1000 ticks; all posted with arg 0 |
| Ignition flag | g_state 0x2000133c | = (CAN 0x122 d0 != 0), CAN1rx_122 @0x08007e58 |
| Mode flag | 0x2000134b | CAN1rx_34E @0x08007fc8 sets it to 1 when CAN 0x34E d5 & 0x0F == 7; no UART path sets it |

### CAN TX events referenced by inbound commands (queue 0)

The StdId, DLC, payload, and g_state gate of each CAN TX event (ev N = job N) are in can_tx_hw.md §2.

### UART TX events referenced by inbound commands (queue 1); all sent via uart_send_packet @0x08009da0 (2E, CMD, LEN, payload, CS)

Ev 2 (0x21), 9 (0x17), 0xA (none), 0xB (0x40), 0x13 (0x30), 0x14 (0xE1): the handler, LEN, and payload of each event are in uart_out_events.md §4.2 and §5.

## 4. Per-command specification

### 0x81 / 0x90 — version query
| Field | Value | Evidence |
|---|---|---|
| Payload | the handler ignores it; LEN must be >= 1 (the ISR rejects LEN 0) | USART1_rx_tx_isr |
| Action | FUN_08005140(1, 0x13) | UARTcmd_81 @0x0800ad14; UARTcmd_90 @0x0800ad3c calls it |
| Reply | 2E 30 10 "603G20240818" 'D'/'S'/'M' 09 00 00 CS | emu: 36 30 33 47 32 30 32 34 30 38 31 38 44 09 00 00 |
| Also sent | after boot (FUN_08004d88), after each 0x82 key (FUN_080016c8), at a mode switch (CAN1rx_34E) | decomp |

### 0x82 — key/button (FUN_080016c8 @0x080016c8)
Key code K: if P1 == 0 and P0 != 0 -> K = P0; if P1 != 0 and P0 == 1 -> K = P1; else the handler ignores the key. K and K|0x80 are equivalent. For each accepted K, the handler also posts UART ev 0x13 (version reply).

Mode 0 (0x2000134b == 0): FUN_080016fc @0x080016fc. The CAN sequence for each key (emu, g_state=1): 0x342 with the listed data, then 0x302 [00 02 00 00 08 00 00 00], then 0x342 [00 00 00 00 00]. The keys marked (302) send 0x302 with the listed data, then the 0x302 default, then 0x342 zeros. 0x2000136a = CAN1 0x34E D[4]&7 (boot default 1, FUN_0800312c).

| K | Write | CAN data |
|---|---|---|
| 01 | 0x2000152c=0x80 | 0x342 [00 80 00 00 00] |
| 02 | 0x2000152d=0x80 | 0x342 [00 00 80 00 00] |
| 03 | 0x2000152e=0x02 | 0x342 [00 00 00 02 00] |
| 04 | 0x2000152d=0x01 | 0x342 [00 00 01 00 00] |
| 05 | 0x2000152d=0x02 | 0x342 [00 00 02 00 00] |
| 06 | 0x2000136a != 0: 0x2000152d=0x0A, CAN ev 0xB; 0x2000136a == 0: CAN ev 6 arg 0x86 (r2 0x08001820-0x0800184a) | 0x2000136a != 0: 0x342 [00 00 0A 00 00]; 0x2000136a == 0: 0x273 [00 00 05 04 20 50 00 00] and UART 0x21 |
| 07 | 0x2000136a != 0: 0x2000152d=0x0B, CAN ev 0xB; 0x2000136a == 0: CAN ev 6 arg 0x87 (r2 0x08001878-0x0800189a) | 0x2000136a != 0: 0x342 [00 00 0B 00 00]; 0x2000136a == 0: 0x273 [00 00 06 04 20 50 00 00] and UART 0x21 |
| 08 | 0x2000152b=0x09 | 0x342 [09 00 00 00 00] |
| 09 | 0x2000152b=0x07 | 0x342 [07 00 00 00 00] |
| 0A | 0x2000152b=0x05 | 0x342 [05 00 00 00 00] |
| 0B | 0x2000152b=0x03 | 0x342 [03 00 00 00 00] |
| 0C | 0x2000152b=0x01 | 0x342 [01 00 00 00 00] |
| 0D | 0x2000152e=0x04 | 0x342 [00 00 00 04 00] |
| 0E | 0x2000152e=0x20 | 0x342 [00 00 00 20 00] |
| 0F | 0x2000152b=0x80 | 0x342 [80 00 00 00 00] |
| 10 | 0x2000152d=0x40 | 0x342 [00 00 40 00 00] |
| 11 (302) | 0x20001541=0x10 | 0x302 [00 02 10 00 08 00 00 00] |
| 12 (302) | 0x20001542=0x04 | 0x302 [00 02 00 04 08 00 00 00] |
| 14 | 0x2000152d = 4 if 0x20001346==0 else 1; sets 0x2000003f/0x20000040=1 if 0x2000131c==0xEA/0xEB and 0x2000131d!=0 | 0x342 [00 00 04 00 00] (0x20001346=0) |
| 15 | 0x2000152d = 5 if 0x20001346==0 else 2; the same side effect | 0x342 [00 00 05 00 00] (0x20001346=0) |
| 16, 50 (302) | 0x20001541=0x40 | 0x302 [00 02 40 00 08 00 00 00] |
| 17, 51 (302) | 0x20001542=0x10 | 0x302 [00 02 00 10 08 00 00 00] |
| 18, 52 (302) | 0x2000153f=0x40 | 0x302 [40 02 00 00 08 00 00 00] |
| other | none | none |

Mode 1 (0x2000134b != 0): FUN_08001b0c @0x08001b0c; for each K, the handler also posts UART ev 2 (0x21).

| K | Write | Immediate CAN |
|---|---|---|
| 01 | 0x20001559=1, 0x20001375=0 | 0x2D3 [00 00 00 00 00 00 01 00] |
| 03 | 0x20001559=2, 0x20001375=0 | 0x2D3 [00 00 00 00 00 00 02 00] |
| 04, 14 | 0x2000136d += 1 (max 0x11); 0x2000136b=0x200007dd; 0x20001375=0; 0x2000003f/0x20000040 cleared per 0x2000131c/1d | none (the periodic 0x273 d5 uses it) |
| 05, 15 | 0x2000136d -= 1 (min 0; >=0x12 -> 0x11); the same side effects | none (0x273 d5) |
| 06 | 0x200007dd/0x2000136b per FUN_08001b0c (emu from zero RAM: both 1) | none (0x273 d3) |
| 07 | 0x200007dd=0 (emu) | none |
| 08..0C | 0x20001377 = K-8 (0..4); 0x2000136b=0x200007dd | none (0x273 d4) |
| 0E | 0x20001558=0x40; 0x2000136b=0x200007dd | 0x2D3 [00 00 00 00 00 40 00 00] |
| 0F | 0x20001375 toggled; 0x2000136b=0x200007dd | none (0x273 d5) |
| 10 | if 0x2000136b==0: 0x2000136b=0x200007dd; else 0x200007dd=0x2000136b, 0x2000136b=0 | none (0x273 d3) |
| 11,12,16,17,18,50,51,52 | same as the mode 0 (302) rows | 0x302 as mode 0 |
| 02, 0D, 13, other | none | none |

### 0x84 — amplifier settings (UARTcmd_84 @0x08009e58)
P0 = item, P1 = value. The handler always posts UART ev 9 (de-dup) -> reply 0x17. The handler posts no CAN event. The values appear in the periodic 0x30F (ev 4, 1000 ticks).

| P0 | State var | 0x30F byte | [static APK] FragmentJeepAudio | emu (0x30F after write) |
|---|---|---|---|---|
| 01 | 0x200013cc | none (UART 0x17 b0 only) | sender not identified; runtime-observed 1712 times as 2E 84 02 01 01 77 (../../../../captures/aucar_runtime/field_20261210_carsettings_can/can_frames_all.txt) | - |
| 02 | 0x200013cd | d0 (0 unless g_state and 0x20001356>=6000) | Volume (btnVolAdd/Sub) | P1=1E -> [1e 00 00 00 00 60 01] |
| 03 | 0x200013ce | d2 | Fader | [00 00 03 ...] |
| 04 | 0x200013cf | d1 | Balance | [00 04 00 ...] |
| 05 | 0x200013d0 | d3 | Bass | [00 00 00 06 ...] |
| 06 | 0x200013d1 | d5 = value\|0x60 | Treble | [.. 67 01] |
| 07 | 0x200013d2 | d4 | Middle | [.. 08 60 01] |
| 08 | reset: 13cc=1, 13cd=0x14, 13ce..13d2=0x0A, 13d3=1, 13d4=1, 13d5=0 | all | no sender | 0x30F [14 0a 0a 0a 0a 6a 01]; UART 0x17 [01 14 0a 0a 0a 0a 0a c0] |
| 09 | 0x200013d5 | d6 = 1/3/5/7 for 0/1/2/other | speed-volume rdbSpeed0..3 = 0..3 | P1=1 -> d6=03 |
| 0A | 0x200013d4 | none (UART 0x17 b7 bit6) | chkSurroundSound | - |
| other | none | - | - | UART 0x17 is still sent |

### 0x85 (UARTcmd_85 @0x08009f60)
| Condition | Writes | Events | CAN (emu) |
|---|---|---|---|
| P4 == 0 | 0x20001446=0, 0x20001448=0 | CAN ev 0x19 arg 0 | 0x243 [00 00 00 00 00 00] |
| P4 != 0 | 0x20001446 = P0<<8\|P1, 0x20001448 = P2<<8\|P3 | CAN ev 0x19 arg 1, twice | 0x243 [01 P0 P1 P2 P3 00] x2 |
The periodic ev 0x19 (1000 ticks, arg 0) also sends 0x243 [00 P0 P1 P2 P3 00]. [static APK] [RUNTIME 2026-12-10] The head unit sends P0..P1 = touch x (BE16), P2..P3 = touch y (BE16), P4 = touch state (sendTouchPosSimpleCmd; ../../../../captures/aucar_runtime/field_20261210_cam/logcat_guided.txt:934-937). The vehicle meaning of 0x243: UNKNOWN.

### 0xC0 — audio source (UARTcmd_C0 @0x0800ad4c)
The handler writes the source code to 0x200013d6. The output goes through the periodic ev 0xD (0x317, then 0x328 text segments).

| P0 | 0x200013d6 | Extra writes | 0x317 d5,d6 | 0x328 text (emu) |
|---|---|---|---|---|
| 00 | 0 | - | 03, 02 | "AUDIO OFF" (ev 0x12) |
| 01 | 1 | 0x200013da = P4<<8\|P3; 0x200013d8 = (P2 & 0x10)!=0 | 00, 00 if AM / 00, 02 if FM | AM (P2 bit4=1): "AM " + 0x200013da as 4 digits (ev 0x13); FM: "FM " + 0x200013da/100 with 2 decimals, for example 10028 -> "100.28" (ev 0x14) |
| 05, 0B | 0x0B | - | 00, 2E | "BLUETOOTH" (ev 0x17) |
| 08 | 8 | 0x200013dd = P6/60, 0x200013de = P6%60 (no reader found) | 00, 26 | "USB" (ev 0x15) |
| other | 7 | - | 00, 0C | "AUX" (ev 0x16) |
The default 0x200013d6 = 7 (FUN_0800312c).

### 0xC7 — date/time fields (UARTcmd_C7 @0x0800ae14)
| Payload | Var | 0x350 byte (periodic ev 1, 1500 ticks) |
|---|---|---|
| P0 | 0x2000135a = P0 + 2000 (u16) | d3 hi, d4 lo |
| P1 | 0x2000135c | d5 |
| P2 | 0x2000135d | d6 |
| P3 & 0x7F | 0x2000135e | d2 |
| P3 bit7 | 0x20001361 = (P3 & 0x80)==0 | d7 = 2 if bit7 clear, 1 if set |
| P4 | 0x2000135f | d1 |
| P5 | 0x20001360 | d0 |
emu: payload [18 0C 09 8E 1E 0F] -> 0x350 [0f 1e 0e 07 e8 0c 09 01]. [static APK] [RUNTIME 2026-12-10] P0 = year-2000, P1 = month, P2 = day, P3 = hour (24-hour mode) or hour|0x80 (12-hour mode, bit 7 = 12-hour flag), P4 = min, P5 = sec (SPJeepCan.java:5515-5536). Runtime frame 2E C7 06 1A 0C 0A 84 02 1F at 12-10 16:02:31 (../../../../captures/aucar_runtime/field_20261210_carsettings_can/can_frames_all.txt:146852).

### 0xC9 (UARTcmd_C9 @0x0800ac60)
The handler executes only if 0x20001352 > 2 (0x20001352 = (CAN 0x322 d2<<8|d3)>>7, CAN1rx_322 @0x080095a0).
| P0 | 0x200013ba | 0x35C d4 (periodic ev 0x11) |
|---|---|---|
| 00 / 08 / 10 / 18 / 20 / 28 / 30 / 38 | 0x1055 / 0x111D / 0x124B / 0x138F / 0x14A2 / 0x15CF / 0x16FC / 0x172E | 10 / 11 / 12 / 13 / 14 / 15 / 16 / 17 |
| other | unchanged | default 0x1100 -> 11 |
The meaning is UNKNOWN.

### 0xCB — key (UARTcmd_CB @0x0800ad24 -> FUN_08001f18 @0x08001f18)
K = P0 (K|0x80 is equivalent). The handler writes the 0x342 template and posts CAN ev 0xB two times: 0x342 [data], then 0x342 [00 00 00 00 00]. There is no UART reply. The mode has no effect on this handler.
| K | Write | 0x342 data (emu) |
|---|---|---|
| 02 | 0x2000152e=0x40 | [00 00 00 40 00] |
| 04 | 0x2000152c = step up of 0x200013e3, 0x2000152f=9 | [00 nn 00 00 09] |
| 05 | 0x2000152c = step down of 0x200013e3, 0x2000152f=9 | [00 nn 00 00 09] |
| 06 | 0x2000152f=0x0D | [00 00 00 00 0d] |
| 07 | 0x2000152f=0x0E | [00 00 00 00 0e] |
| 08 | 0x2000152b=0x50 | [50 00 00 00 00] |
| 09 | 0x2000152b=0x30 | [30 00 00 00 00] |
| 0A | 0x2000152b=0x10 | [10 00 00 00 00] |
| 10 | 0x2000152e=0x10 | [00 00 00 10 00] |
| 20 | 0x2000152e=0x01 | [00 00 00 01 00] |
Step rules (0x200013e3 / 0x200013e9 from CAN1rx_37A @0x0800942c): 0x200013e3 == 0x7F -> no action. 0x200013e9 == 0: up: 00->3C, 7E->7E, 54->7E, else +1; down: 7E->54, 00->00, 3C->00, else -1. 0x200013e9 != 0: up: 00->14, 7E->7E, 24->7E, else +1; down: 7E->24, 00->00, 14->00, else -1. (emu verified for the listed cases.)

### 0xE0 — firmware update (UARTcmd_E0 @0x0800ad44 -> FUN_08005a24 @0x08005a24)
State: 0x20001150 = block count (size>>6), 0x2000114c = blocks written, 0x20001154 = XOR accumulator, 0x20001158 = flash write pointer.
| P0 | Payload | Action | Reply 0xE1 |
|---|---|---|---|
| 01 | - | 0x20001150 = 0 | 00 |
| 02 | P1..P4 = size (BE u32) | blocks = size>>6; valid 0x10..0x3C0 (1024..61440 B): write ptr = 0x08010000, counters 0, I2C1/I2C2 PE cleared; if *(u16*)0x0801F802 != 0xFFFF: flash unlock, erase 32 x 2 KB pages 0x08010000..0x0801FFFF (FUN_0800451c), lock | 00 then 81; invalid size: 02 |
| 03 | LEN must be 0x41; P1..P64 = 64 data bytes | the handler ignores the frame if LEN != 0x41 or blocks == 0. Data block (written != blocks-2): at the first block, writes 0x0000 to 0x0801F802; programs 32 halfwords, byte value = wire byte - 1; XOR accumulator ^= BE32 of each 4 wire bytes; written += 1 | 81 |
| 03 | final block (written == blocks-2): P1..P4 = expected XOR (BE u32) | if match and *(u16*)0x08012002 == 0x3831 and *(u16*)0x08012004 == 0x4757 (bytes "18WG" at staged offset 0x2002; current image has "GD18WGL1318V001 " at file offset 0x2000): programs 0x55AA at 0x0801F800 | 81; mismatch: 03 and the state is cleared |
| 04 | - | if written == blocks-2: the reply (UART ev 0x14 arg 0x0A0A), then an infinite loop (IWDG reset); else the reply only; the handler clears blocks | 0A (both cases) |
| other | - | none | none |
The bootloader (0x08000000-0x08000FFF) is not in the image. The use of the 0x55AA flag / copy from 0x08010000 by the bootloader is UNKNOWN. This path has no jump to 0x08000000 and no SCB AIRCR reset (the only AIRCR write: FUN_08004ea0 @0x08004ea0 called with 0x500 = priority grouping, no SYSRESETREQ).

## 5. UARTcmd_C6 sub-command table (UARTcmd_C6 @0x08009fc8)
Payload P0 = item, P1 = value. The default path writes the 0x314 template (0x20001517 feature, 0x20001518 op, 0x20001519 value) and posts CAN ev 9, 9, 0xA, 0xA (FUN_08005238, no de-dup). The resulting CAN (emu, g_state=1; items 0x00..0xFF, values 0,1,2,3,4,5,0x14,0x1E,0x28,0x3C,0x5A,0xFF): 0x314 [F op val] x2, then 0x314 [00 00 00] x2. Op 1 = value 0, op 2 = value != 0, op 3 = enumerated value. Items not in the table: no write, no event, no reply. Dispatch: TBB @0x08009fe4 (items 0-8), TBH @0x08009ff8 (0x21-0x29), @0x0800a012 (0x31-0x41), @0x0800a06c (0xA5-0xAD), compare chains elsewhere.

| P0 | P1 accepted -> 0x314 [feature op value] | [static APK] Android control (file: R.id / field) |
|---|---|---|
| 00 | ignored; no template write -> 0x314 [00 00 00] x4 | Language: rdbEnglishUK..rdbRussian, value = language index (FragmentJeepLanguage) |
| 01 | 0 -> [0B 03 00]; !=0 -> [0B 03 01] | Units: rdbAmerican=0, rdbMetric=1, rdbUnitsCustom=2 |
| 03 | value ignored: 0x20001395 ^= 1; UART ev 0xB arg 1 + ev 2; 0x314 [00 00 00] x4 | Units: rdbKM=0, rdbMi=1 |
| 04 | value ignored: 0x20001398 ^= 1; same as 03 | Units: rdbCentigrade=0, rdbFahrenheit=1 |
| 05 | value ignored: 0x20001396 = (+1) mod 4; same as 03 | Units: rdbLKM=0, rdbKML=1, rdbMPGUS=2, rdbMPGUK=3 |
| 07 | value ignored: 0x20001397 = (+1) mod 3; same as 03 | Units: rdbPsi=0, rdbKpa=1, rdbBar=2 |
| 08 | value ignored: 0x20001394 ^= 1; same as 03 | Units: rdbSpeedKM=0, rdbSpeedMi=1 |
| 20 | 1E/3C/5A -> [0E 03 v]; other -> [0E 03 00] | Lights: rdbHeadlightDelay0..3 = 0/30/60/90 |
| 21 | 1E/3C/5A -> [16 03 v]; other -> [16 03 00] | Lights: rdbApproach0..3 = 0/30/60/90 |
| 23 | [07 1/2 v!=0] | Lights: chkLockcarFlash (bLockCarTurningLightsFlashing) |
| 24 | [1A 1/2 v!=0] | Lights: chkDaytimeLights (bDaytimeRunningLights) |
| 26 | [0F 1/2 v!=0] | MirrorsWipers: chkHeadlightWiper (bHeadlightWipersStartAutomatically) |
| 27 | [31 1/2 00] (value byte always 0) | MirrorsWipers: chkMirrorDimer (bDimmingRearviewMirror) |
| 28 | [1B 1/2 v!=0] | Lights: chkAutoDimHighBeam (bAuto_DimmingHighBeams) |
| 30 | [01 1/2 v!=0] | DoorLock: chkDoorLocking (bAutomaticDoorLocking) |
| 31 | [02 1/2 v!=0] | DoorLock: chkAutoUnLock (bAutomaticallyUnlock) |
| 32 | [07 1/2 v!=0] | DoorLock: chkFlashlightWithLock (bLockCarTurningLightsFlashing) |
| 33 | 1 -> [05 03 01]; 2 -> [05 03 02]; other -> [05 03 00] | DoorLock: chkSoundHornWithLock when mLogoType==273 |
| 34 | [04 1/2 v!=0] | DoorLock: rdbKeyFobAllDoors=0, rdbKeyFobAllDrivers=1 |
| 36 | [24 1/2 v!=0] | DoorLock: chkPassiveEntry (bKeylessEntry) |
| 37 | 1 -> [05 03 01]; 2 -> [05 03 02]; other -> [05 03 00] | DoorLock: chkSoundHornWithLock / rdbSoundHornWithLockOff=0, First=1, Second=2 |
| 38 | [12 1/2 v!=0] | DoorLock: chkPersonalization (bSmartKeyPersonalization) |
| 39 | [56 1/2 v!=0] | DoorLock: chkTailDoorAlarm (bPowerTailgateAlarm) |
| 3A | [56 1/2 v!=0] | DoorLock: chkPowerLiftGate (bDoorAlarm) |
| 3B | [27 1/2 v!=0] | DoorLock: chkRemoteStart (bRemoteStartHum) |
| 40 | 1E/3C/5A -> [0E 03 v]; other -> [0E 03 00] | EngineOff: rdbHeadlightDelay0..3 = 0/30/60/90 |
| 41 | 03/14/28 -> [10 03 v]; other -> [10 03 00] | EngineOff: rdbPowerDelay0..3 = 0/3/20/40 |
| 42 | [13 1/2 v!=0] | EngineOff: bSeatConvenientAccess |
| 50 | 0..4 -> [35 03 v]; >4 -> ignored (no event) | no sender |
| 51 | 0..3 -> [4C 03 v]; >3 -> ignored | no sender |
| 90 | 0 -> [28 01 00]; 1 -> [28 03 01]; 2 -> [28 02 02]; other -> [28 01 00] | Other: rdbHeatOff=0, rdbHeatRemote=1, rdbHeatAll=2 |
| A0 | 0 -> [09 03 01]; !=0 -> [09 03 02] | Safety: rdbSound=0, rdbSoundDisplay=1 |
| A1 | 1 -> [54 03 01]; 2 -> [54 03 02]; other -> [54 03 00] | Safety: rdbLowFront=0, rdbMediumFront=1, rdbHighFront=2 |
| A2 | same as A1 (feature 0x54) | Safety: rdbLowRear=0, rdbMediumRear=1, rdbHighRear=2 |
| A3 | [89 03 v!=0] | Safety: chkBrakeAssit (bRearRadarParkAssist) |
| A4 | [46 03 v!=0] | Safety: chkGuidelineOn (bParkingGuideLinesParkview) |
| A5 | [46 03 v!=0] | Safety: chkImageLine (bParkingParkViewImageLine) |
| A6 | [21 1/2 v!=0] | Safety: chkHillStartAssist (bHill_StartAssist); item 0x10 when mLogoType==273 (no handler for 0x10) |
| A7 | [86 1/2 v!=0] | Safety: chkTireFill (bTireFillingAssistance, customer 53 logos 210-213) and rdbPaddleShiftingDisable=0/Enable=1 |
| A8 | 1 -> [68 03 01]; 2 -> [68 03 02]; other -> [68 03 00] | Safety: chkTraction (bTractionControlButton) |
| AC | 1 -> [23 03 01]; 2 -> [23 03 02]; other -> [23 03 00] | Safety: rdbBusySpotOff=0, rdbBusySpotLight=1, rdbBusySpotLightAlarm=2 |
| AD | [15 1/2 v!=0] | Safety: chkMirrorOn (bReversingRearviewMirror) |
| AF | [0D 1/2 v!=0] | MirrorsWipers: chkWiperOn (bRain_sensingWipers) |
| D0 | [14 1/2 v!=0] | Suspention: chkAutoAjust (bOnOffAutomaticallyAdjust) |
| D1 | [34 1/2 00] | Suspention: chkTireJack (bTireJack) |
| D2 | [3D 1/2 00] | Suspention: chkTransportMode (bTransportMode) |
| D3 | [36 1/2 00] | Suspention: chkWheelCalibration (bWheelCalibrationMode) |
| D4 | [37 1/2 00] | Suspention: rdbAll=0, rdbWarning=1; Brake: rdbMenuOff=0, rdbMenuOn=1 |
| D5 | value ignored: 0x20001546=4, CAN ev 0xC -> 0x302 [00 02 00 00 08 00 00 04] (one time) | Suspention: chkAeroMode (customer 53 logos 210-213) / chkAutoEntryOrExitSuspension (mAirSupplierID 12) |
| E4 | [48 1/2 00] | no sender |
| E5 | [49 1/2 00] | no sender |
| E6 | [33 1/2 00] | no sender |
| EA | [C3 03 v!=0] | PowerFlow: Battery_Charge=1, Battery_Save=0; array {C6,02,EA,v,00} (3 payload bytes, LEN field 2; CS mismatch at firmware if forwarded verbatim; head-unit MCU handling UNKNOWN) |
| EB | value ignored: 0x20001543 \|= 0x20, CAN ev 0xC -> 0x302 [00 02 00 00 28 00 00 00] | Dyno: tvSport=0, tvTrack=1; array {C6,02,EB,v,00} (3 payload bytes, LEN field 2; CS mismatch at firmware if forwarded verbatim; head-unit MCU handling UNKNOWN) |
| EC | 0: 0x200013ca -= 1 (min 1); !=0: += 1 (max 0x12); UART ev 0xB arg 0xD1 -> 0x40 [D1 b1 13ca 00]; no immediate CAN; 0x3A0 d7 = T[0x200013ca] in periodic ev 0x18 | no sender |
| F0 | [89 03 v!=0] | Safety: chkAutoParking (bBackRadarAutomaticParking) |

Units reply (items 03/04/05/07/08): UART 0x40 [01 b1 00 00]. FUN_08009c84 @0x08009c84 builds b1:
| Bit(s) | Source | Encoding |
|---|---|---|
| 0 | 0x20001399 (CAN1rx_332 @0x08008ae0) | 1 if ==1 |
| 1-2 | 0x20001396 (item 05) | 0 -> 0b10, 1 -> 0b11, 2 -> 0b00, 3 -> 0b01, other -> 0b10 |
| 3 | 0x20001395 (item 03) | 0 if ==1, else 1 |
| 4 | 0x20001398 (item 04) | 0 if ==1, else 1 |
| 5-6 | 0x20001397 (item 07) | 0 -> 00, 1 -> 01, 2/other -> 10 |
| 7 | 0x20001394 (item 08) | 0 if ==1, else 1 |
emu: all-zero state -> after item 05 b1 = 0x9E; state {1396=1,1395=1,1398=1,1397=2,1394=1,1399=1} -> b1 = 0x47 (b1 = 0x41 only with 0x20001396 == 2).

[static APK] C6 items that the Canbus app sends and that have no firmware handler (the firmware accepts the frame; the frame has no effect), 46 items. FragmentJeep*: 10, 25, 29, 2A, 2B, 35, 3C, 43, 44, 60-6B (FragmentJeepAuxSwitches), 82, 83, 98, 99, A9, AA, AB, AE, B0, B1, B8, B9, BA, BB, BC, BD, C1, CC, D6, D7, D8, F1, F2. FragmentDaqieSet.java:801: E3 (Remote Start, customerType 4/61). SPJeepCan.java:658: 45. Runtime-observed: 3C, E3 (../../../../captures/aucar_runtime/field_20261210_carsettings_can/toggle_window.txt:5120,5840), 45 (can_frames_all.txt:44).

## 6. Update / version / car-type summary

| Function | Inbound path | Evidence |
|---|---|---|
| Version query | 0x81, 0x90 (LEN>=1) -> reply 0x30 "603G20240818"+D/S/M | UARTcmd_81 @0x0800ad14, FUN_0800bf50 @0x0800bf50 |
| Firmware update | 0xE0 sub 1-4, reply 0xE1 | FUN_08005a24 @0x08005a24, FUN_0800b6fa @0x0800b6fa |
| Reset after update | 0xE0 sub 4 when complete: E1 [0A] then busy loop (IWDG) | FUN_0800b6fa |
| Bootloader entry / jump 0x08000000 | none found in UART handlers | UART_CMD_TABLE handlers |
| Car-type selection | This is not a UART command. UART ev 1 handler FUN_0800b7f0 @0x0800b7f0: when it receives arg 0x4102 50 consecutive times, it toggles 0x2000134a, erases 0x08010000-0x0801FFFF, writes 0x2000134a to 0x0801F804, drives GPIOC pin 5 (FUN_08003d22), then enters a busy loop. FUN_08004750, FUN_08004a20, FUN_0800672c (key inputs) post UART ev 1; inbound UART does not. At boot, 0x2000134a is loaded from 0x0801F804 if < 2 | decomp |
| Mode M/D/S | from CAN 0x34E (CAN1rx_34E), not UART | decomp |
