# CAN MCU firmware 603G20240818: CAN TX frames and HW/init configuration

Binary: `simplecanupdate_dec_minus1.bin`, base 0x08001000. Evidence types: **D** = Ghidra decompile (`ghidra/fn/*.c`); **A** = r2 disassembly; **E** = Unicorn 2.1.4 emulation of the function from this binary (the scatter-load routine of the image (0x0800118c) decompressed the RW data; FUN_08002754 and FUN_0800312c initialised the RAM); **W** = community JL spreadsheet/DBC label [WEB, unverified]. Byte numbering: D0 = the first data byte.

## 1. TX architecture

| Item | Value | Function / address | Ev |
|---|---|---|---|
| Transmit primitive | StdPeriph CAN_Transmit. The function uses the first empty mailbox (TME0..2). If no mailbox is empty, the function drops the frame (no retry, no TX IRQ, no completion check). | CAN_Transmit 0x0800259a | D |
| Bus used for TX | CAN1 (0x40006400) at each call site. No CAN_Transmit call uses CAN2. | 26 caller functions 0x08006ae0..0x08007c40 | D |
| ID type | Standard 11-bit, IDE=0, RTR=0 at each site | all TX functions | D,E |
| TX job table | 26 entries {fnptr} at 0x0800c35c, index = job id 0x00..0x19 | data 0x0800c35c | A |
| TX job queue | queue #0: a ring of 40 entries {u8 job, u8 -, u16 arg} at 0x200007e4 (stride 0xa2 per queue; queue #1 = UART TX jobs) | enqueue FUN_08005238 (no de-dup), FUN_08005140 (de-dup on job+arg); dequeue FUN_08005090 | D |
| TX dispatcher | A scheduler task with a period of 15 ms. Each run removes **one** job from the queue and calls table[job](arg). | FUN_080026c0, registered in FUN_08004d88 (`FUN_08004f50(0x080026c1,0,0xf)`) | D |
| Dispatcher gate | The dispatcher runs only if CAN state (0x20000030) == 3 AND ms-since-ignition-off (0x20001358) <= 5000. If not, the dispatcher does not drain the queue (the entries stay in the queue; queue full -> new entries discarded). | FUN_080026c0 | D,A |
| Per-function gate | Most TX functions also require `g_state` (0x2000133c) != 0. | Refer to table 2, column "ign" | D |
| `g_state` source | CAN1 RX 0x122: g_state = (D0 != 0). The initial value at boot is 1 (FUN_0800312c). FUN_08003f9c sets the value to 0 at sleep entry. | CAN1rx_122 0x08007e58 | D |
| 0x20001358 | +1 per ms while g_state==0; reset to 0 while g_state!=0 | FUN_080030d0 | D |
| 0x20001356 | +1 per ms while g_state!=0 (ms since ignition on); reset to 0 when 0x122 D0==0 | FUN_080030d0, CAN1rx_122 | D |
| Periodic source | 1 ms tick job FUN_08005dc8 -> FUN_08002708. For each job 1..0x19, the function decrements the u16 counter at 0x2000147c+4*job. At 0, the function reloads the counter from 0x2000147e+4*job and enqueues the job (arg 0). | FUN_08002708 | D |
| Periods (reload, ms) | job1=1500, job4=1000, job5=100, job6..8=1000, job0xb..0xd=1000, job0x11=1000, job0x18=1000, job0x19=1000; all other jobs 0 (not periodic). No runtime writer of the reload table was found. | FUN_08002754 | D |
| Tick | SysTick LOAD = SystemCoreClock/1000 - 1; the initial value of SystemCoreClock (0x20000000) is 72 000 000 -> 1 ms | FUN_08005d58(1000), FUN_08004fa8 | D,E |

## 2. TX frames (all CAN1, StdId, IDE=0, RTR=0); the meaning of the payload bytes is UNKNOWN, except for the listed byte sources; [W] labels are unverified; the UART CMD numbering that the head-unit MCU sees is UNKNOWN (the CMD bytes in this file are CAN-MCU-side 0x2E frames)

| Job | StdId | DLC | TX function | ign | Trigger | Payload (D0..D7) | W label |
|---|---|---|---|---|---|---|---|
| 0x01 | 0x350 | 8 | FUN_08007c40 | yes | periodic 1500 ms | D0=sec(0x20001360) D1=min(0x2000135f) D2=hour(0x2000135e) D3..D4=year BE(0x2000135a) D5=month(0x2000135c) D6=day(0x2000135d) D7=(0x20001361==1)?2:1. Source UART CMD 0xC7: year=p0+2000, month=p1, day=p2, hour=p3&0x7F, 0x20001361=((p3&0x80)==0), min=p4, sec=p5. Default (E): `00 00 11 07 E3 03 14 02` | DateTime |
| 0x02 | 0x43C | 8 | FUN_08006e84 (RAM 0x200014e4) | no | event: CAN1rx_401 (D1==1) or one-shot FUN_08003014 | Refer to table 2a. | "CAN BUS CONTROLLER" |
| 0x03 | 0x43F | 8 | FUN_08007bd0 (RAM 0x200014f8) | no | event: CAN1rx_401, CAN1rx_43E, FUN_08003014 | Refer to table 2a. | "CAN BUS CONTROLLER" |
| 0x04 | 0x30F | 7 | FUN_08006e9c | no | periodic 1000 ms | D0 = (g_state && 0x20001356>=6000) ? 0x200013cd : 0; D1=0x200013cf; D2=0x200013ce; D3=0x200013d0; D4=0x200013d2; D5=0x200013d1\|0x60; D6 = {0x200013d5: 0->1, 1->3, 2->5, else 7}. UART CMD 0x84 {item p0, value p1} sets the values: item2->0x13cd, 3->0x13ce, 4->0x13cf, 5->0x13d0, 6->0x13d1, 7->0x13d2, 9->0x13d5, 8 = defaults. Default (E, ign<6 s): `00 0A 0A 0A 0A 6A 01` | RADIO AMPLIFIER |
| 0x05 | 0x12B | 1 | FUN_08006f64 | no (value depends) | periodic 100 ms | D0 = g_state ? 0x03 : 0x00 | UNKNOWN |
| 0x06 | 0x273 | 8 | FUN_08006bec -> FUN_08006c14 (0x2000134b==0) or FUN_08006c80 (0x2000134b!=0, RAM 0x20001570) | yes | periodic 1000 ms (arg 0); FUN_08006bec also enqueues UART job 2 | 134b==0: D2 = arg==0x87?6 : arg==0x86?5 : 0; D3=0x04 D4=0x20 D5=0x50, rest 0 (E: `00 00 00 04 20 50 00 00`). FUN_080016fc enqueues job 6 with arg 0x86/0x87 for key codes 0x86/0x87 when 0x2000136a == 0 (A: 0x08001842, 0x08001892; uart_in_cmds.md §4 "0x82"). 134b!=0: D3 = 0x2000136b<<2; D4 = {0x20001377: 0->0x24,1->0x1C,2->0x14,3->0x0C,4->0x04,else 0x24}; D5 = 0x20001375!=0 ? 0x04 : (0x2000136d==0 ? 0x04 : 0x2000136d==0x11 ? 0xF8 : (0x2000136d-1)*4+0x40); rest 0 | AC FAN & TUNER UP/DOWN BUTTONS |
| 0x07 | 0x2D3 | 8 | FUN_08006d80 -> FUN_08006da0 / FUN_08006dec (RAM 0x20001548; D0..D7 = 0x20001553..0x2000155a) | yes | periodic 1000 ms + key events (section 4; uart_in_cmds.md §4 "0x82") | Sends the RAM bytes, then: 134b==0 -> all 8 bytes cleared; 134b!=0 -> D0=0x07, D1..D7=0 | HVAC/RADIO/ESS/TRACTION BUTTONS |
| 0x08 | 0x2D4 | 8 | FUN_08006e38 (RAM 0x2000155c) | yes | periodic 1000 ms + key 0x46 | Sends the RAM bytes, then clears all bytes; key 0x46 sets D0=0x40 | HEATED SEATS / HEATED WHEEL BUTTONS |
| 0x09 | 0x314 | 3 | FUN_08006ff8 (RAM 0x2000150c; D0..D2 = 0x20001517..0x20001519) | no | UART CMD 0xC6 (uart_in_cmds.md §5) | Sends D0..D2 as set | WRITE-ONLY RADIO SETTINGS |
| 0x0A | 0x314 | 3 | FUN_08007010 (RAM 0x2000150c) | no | UART CMD 0xC6 | Clears D0..D2, then sends: `00 00 00` | same |
| 0x0B | 0x342 | 5 | FUN_08007ad4 (RAM 0x20001520; D0..D4 = 0x2000152b..0x2000152f) | yes | periodic 1000 ms + key events (section 4; uart_in_cmds.md §4 "0x82", "0xCB") | Sends the RAM bytes, then clears D0..D4 | SPECIAL HVAC CONTROLS |
| 0x0C | 0x302 | 8 | FUN_08007b14 (RAM 0x20001534; D0..D7 = 0x2000153f..0x20001546) | yes | periodic 1000 ms + key events + UART C6 items 0xD5/0xEB | Sends the RAM bytes, then resets them to `00 02 00 00 08 00 00 00` | UCONNECT CAMERA VIEW |
| 0x0D | 0x317 | 8 | FUN_08007038 | yes | periodic 1000 ms | Refer to 2b. Enqueues four 0x328 jobs (arg 1..4), then transmits 0x317 | UNKNOWN |
| 0x0E | - | - | FUN_08007314 (empty) | - | - | none | - |
| 0x0F | 0x252 | 8 | FUN_08006fb4 | yes | **no enqueue site was found** | all 0 | REAR AXLE FORCE SENSORS? |
| 0x10 | 0x314 | 3 | FUN_08007be8 | yes | **no enqueue site was found** | `94 03 03` | WRITE-ONLY RADIO SETTINGS |
| 0x11 | 0x35C | 6 | FUN_08007b68 | yes | periodic 1000 ms | D0..D3=0, D4 = high byte of 0x200013ba, D5=0. Default 0x200013ba=0x1100 -> D4=0x11. UART CMD 0xC9 (only if 0x20001352>2; 0x20001352 = CAN1 0x322 D2..D3 >>7): p0 0x00/0x08/0x10/0x18/0x20/0x28/0x30/0x38 -> D4 0x10/0x11/0x12/0x13/0x14/0x15/0x16/0x17 | UNKNOWN CONSTANT / COMPASS HEADING "B" |
| 0x12 | 0x328 | 8 | FUN_08007884 | yes | via job 0x0D | text "AUDIO OFF" (2c) | EVIC MUSIC INFO DISPLAY |
| 0x13 | 0x328 | 8 | FUN_08007318 | yes | via job 0x0D | text "AM " + AM freq (2c) | same |
| 0x14 | 0x328 | 8 | FUN_080076e4 | yes | via job 0x0D | text "FM " + FM freq (2c) | same |
| 0x15 | 0x328 | 8 | FUN_080079ac | yes | via job 0x0D | text "   USB   " | same |
| 0x16 | 0x328 | 8 | FUN_08007494 | yes | via job 0x0D | text "   AUX   " | same |
| 0x17 | 0x328 | 8 | FUN_080075bc | yes | via job 0x0D | text "BLUETOOTH" | same |
| 0x18 | 0x3A0 | 8 | FUN_08006b58 | no | periodic 1000 ms (arg 0) | D0..D3=0, D4=0x20, D5=D6=0, D7 = tbl[0x200013ca]; then D[arg>>8] = arg&0xFF (arg 0 -> D0=0). tbl (20 B, copied from 0x08006bd0): `4B 4B 50 51 52 47 49 3E A5 B2 3D 3F 40 4D 4C 41 4E 4F 4A 00`; the default index is 1 (D7=0x4B); the range is 1..0x12 via UART C6 item 0xEC (v==0: -1, v!=0: +1). E default: `00 00 00 00 20 00 00 4B` | UNKNOWN UCONNECT VIEW? |
| 0x19 | 0x243 | 6 | FUN_08006ae0 | no | periodic 1000 ms (arg 0) + UART CMD 0x85 | D0=arg; D1..D2 = 0x20001446 BE; D3..D4 = 0x20001448 BE; D5=0. UART 0x85: p4!=0 -> 0x20001446=(p0,p1), 0x20001448=(p2,p3), job enqueued two times with arg 1 (E: `01 01 02 03 04 00` for p=01 02 03 04 05); p4==0 -> both 0, enqueued one time with arg 0. The head unit sends p0..p1 = touch x, p2..p3 = touch y, p4 = touch state (uart_in_cmds.md §4 "0x85"). The vehicle meaning: UNKNOWN | UNKNOWN CONSTANT |

ign = the function returns and does not transmit when g_state==0.

### 2a. 0x43C / 0x43F payloads (event only)

| Trigger | 0x43C D0..D7 | 0x43F D0..D7 | Function | Ev |
|---|---|---|---|---|
| CAN1 RX 0x401 with D1==0x01 | rx.D0 3C 04 02 00 0B 00 01 | rx.D0 3F 04 02 00 01 00 01 | CAN1rx_401 0x08007d5c | D |
| CAN1 RX 0x401 with D1!=0x01 | one-shot task FUN_08003014 after 500 ms: | | FUN_08003014 | D |
| - FUN_08003014, 0x20001345==0 (no 0x43E received since boot) | FD 3F 04 0F 00 00 00 01 | FD 01 04 0F 00 00 00 01 | | D |
| - FUN_08003014, 0x20001345!=0 | FD 3E 04 00 00 00 00 01 | not sent | | D |
| CAN1 RX 0x43E (sets 0x20001345=1); if rx.D1 != 0x3E | not sent | FD 01 BF 0F 00 00 00 01 | CAN1rx_43E 0x08007e00 | D |
| RAM template at init (never transmitted without changes) | FE 3C 3F FF FF FF FF FF | FE 3F 3F FF FF FF FF FF | FUN_08002754 | D,E |

There is no other periodic keep-alive/NM frame. 0x43C/0x43F are the only frames that the firmware sends in response to CAN RX (0x401/0x43E).

### 2b. 0x317 + 0x328 sequence (job 0x0D, every 1000 ms, ign required)

| 0x200013d6 (source, from UART CMD 0xC0) | 0x317 D0..D7 (E) | 0x328 job |
|---|---|---|
| 0 (C0 p0=0) | 00 00 00 00 00 03 02 00 | 0x12 AUDIO OFF |
| 1, 0x200013d8==1 (C0 p0=1, p2 bit4=1) | 00 00 00 00 00 00 00 00 | 0x13 AM |
| 1, 0x200013d8==0 (C0 p0=1, p2 bit4=0) | 00 00 00 00 00 00 02 00 | 0x14 FM |
| 8, 9, 0x10 (C0 p0=8 -> 8) | 00 00 00 00 00 00 26 00 | 0x15 USB |
| 5, 0x0B (C0 p0=5/0x0B -> 0x0B) | 00 00 00 00 00 00 2E 00 | 0x17 BLUETOOTH |
| 6, 7, other (C0 other p0 -> 7; boot default 7) | 00 00 00 00 00 00 0C 00 | 0x16 AUX |

UART 0xC0 p0=1: 0x200013da = p3 \| p4<<8 (frequency).

Frame order on the bus: 0x317, then 0x328 seg(arg1), seg(arg2), seg(arg3), seg(arg4) in the subsequent dispatcher slots (>= 15 ms apart).

### 2c. 0x328 segmented text framing (E: FUN_08007318/76e4/7884/79ac/7494/75bc with arg 1..4)

| Frame (arg) | D0 | D1 | D2..D7 |
|---|---|---|---|
| 1 | 0x20 | 0x41 | chars 1-3, UTF-16BE (00 c 00 c 00 c) |
| 2 | 0x10 | 0x01 | chars 4-6, UTF-16BE |
| 3 | 0x00 | 0x01 | chars 7-9, UTF-16BE; unused chars = 00 00 |
| 4 | 0x00 | 0x00 | 00 00 00 00 00 00 |

D0 high nibble = 2,1,0 (descending segment index). D1 bit6 is set in the first segment only. D1 bits1..0 = 1 in the text segments and 0 in segment 4. The DLC is always 8. The text is a fixed 9-character field, with padding 0x0000 (AM) or 0x0020 (USB/AUX). DBC [W] `MusicInfo` (808): LineNum = D0 bits7..4, NewLine = D1 bit6, Type = D1 bits1..0, Text = D2..D7.

| Text | Segment payloads (E) |
|---|---|
| AUDIO OFF | `20 41 00 41 00 55 00 44` / `10 01 00 49 00 4F 00 20` / `00 01 00 4F 00 46 00 46` / zeros |
| AM, f=0x200013da (kHz) | "AM " / (f>=1000?'1':' '), (f%1000)/100, (f%100)/10 / f%10, 00 00, 00 00. E f=1430: `20 41 00 41 00 4D 00 20` / `10 01 00 31 00 34 00 33` / `00 01 00 30 00 00 00 00` |
| FM, f=0x200013da (10 kHz) | "FM " / (f>=10000?'1':' '), (f%10000)/1000, (f%1000)/100 / '.', (f%100)/10, f%10. E f=10150: "FM 101.50" |
| USB | "   " / "USB" / "   " |
| AUX | "   " / "AUX" / "   " |
| BLUETOOTH | "BLU" / "ETO" / "OTH" |

## 3. UART CMD 0xC6 {item=p0, value=p1} -> 0x314

The 0xC6 item table (0x314 feature, op, value; items 0xD5/0xEB -> 0x302; item 0xEC -> 0x3A0 index) is in uart_in_cmds.md §5 (handler UARTcmd_C6 0x08009fc8).

## 4. Key events -> 0x342 / 0x302 / 0x2D3 / 0x2D4 (E: FUN_080016c8 0x080016c8, codes 0x00..0xFF; code and code\|0x80 give the same results; an action occurs only on a release event, event byte = 0)

Key event bytes (FUN_08004750 / FUN_0800672c): press = code<<8\|1, hold >1200 ms = code<<8\|2 repeated every 100 ms, release = code<<8\|0.

### 4a. 0x2000134b == 0 (FUN_080016fc) and 4b. 0x2000134b != 0 (FUN_08001b0c)

The effect of each code (UART 0x82 K = code & 0x7F) in each mode is in uart_in_cmds.md §4 "0x82".

### 4c. Codes 0x40..0x7F (FUN_0800b7f0 = UART job 1 handler, table 0x0800c0a8 entry 1; release event; enqueue with de-dup)

| Code | Effect |
|---|---|
| 0x41 | 0x2D3 D4=0x02, job 7 |
| 0x42 | 0x2D3 D1=0x24, job 7 |
| 0x43 | 0x2D3 D7=0x01, job 7 |
| 0x44 | 0x2D3 D7=0x02, job 7 |
| 0x45 | 0x2D3 D3=0x20, job 7 |
| 0x46 | 0x2D4 D0=0x40, job 8 |
| 0x40, 0x47..0x7F | job 7, no byte change |
| 0x43 hold event (0x4302) | re-arms one-shot FUN_08003200 after 4000 ms |
| 0x41 hold event (0x4102) 50 consecutive times | toggles 0x2000134a, erases flash 0x08010000-0x0801FFFF (32 x 2 KB), writes 0x2000134a to 0x0801F804, PC5 low, loops until IWDG reset |

### 4d. Key code sources

| Source | Codes | Path | Ev |
|---|---|---|---|
| UART CMD 0x82 | p1==0: code=p0 (p0!=0); p1!=0 and p0==1: code=p1 | UARTcmd_82 -> FUN_080016c8(code<<8) (release only) | D |
| UART CMD 0xCB | code=p0 | FUN_08001f18 (uart_in_cmds.md §4 "0xCB") | D |
| ADC buffer[2] = ADC1 ch6 (PA6), value>>4 of 12-bit | 0x00-0x0A:0xEA, 0x1D-0x31:0x42, 0x3E-0x52:0x43, 0x65-0x79:0xEB, 0x86-0x9A:0x8C, 0xAB-0xBF:0x46, 0xC9-0xDD:0x41 (table RAM 0x20000059, E) | FUN_080047e8 (30 ms) -> FUN_080067f0 -> FUN_08004750 -> UART job 1 -> FUN_0800b7f0 | D,E |
| CAN1 RX 0x318, 0x22D (steering-wheel per [W]) | 0x01..0x12 | FUN_08004750 -> FUN_0800b7f0: codes with bits7..6 = 00 -> UART CMD 0x20 {code, event} to head unit; **no CAN TX** | D |
| FUN_08004a20 (inputs 0x2000003b..3e from FUN_08004570/FUN_08004660, 3 ms task FUN_08004d48) | 0x84,0x85,0x86,0x87,0x94,0x95 direct; UART job 1 codes 0x01..0x04,0x19,0x1A | | D |
| code 0x99 (release) | cycles 0x89 -> 0x8A -> 0x8B -> 0x88 | FUN_0800b7f0 | D |
| code 0xEA / 0xEB | if 0x2000003f / 0x20000040 < 3: FUN_080016c8(0x9000+event); else UART 0x20 {0x1B, event} | FUN_0800b7f0 | D |

## 5. UART CMD 0xCB -> 0x342 (E: FUN_08001f18, release only, code\|0x80)

The 0x342 bytes for each code, the jobs, and the step rules of 0x200013e3/0x200013e9 are in uart_in_cmds.md §4 "0xCB" (K = code & 0x7F).

## 6. Bus load / timing facts

| Item | Value | Ev |
|---|---|---|
| Max TX rate | 1 frame / 15 ms (66.7 frames/s) | FUN_080026c0, task period 0xF |
| Periodic load at ign on | 0x12B 10/s; 0x350 0.67/s; 0x30F,0x273,0x2D3,0x2D4,0x342,0x302,0x317,0x35C,0x3A0,0x243 1/s each; 0x328 4/s | table 2 |
| First periodic TX | counter = reload at FUN_08002754 (boot) -> first enqueue at t = period | FUN_08002754 |
| TX at boot without 0x122 | g_state=1 at boot -> all periodic frames are sent when CAN state 3 is reached | FUN_0800312c, FUN_080026c0 |
| TX after ignition off | The ign-gated functions stop. The dispatcher continues to drain the queue for 5000 ms (0x12B D0=0, 0x30F D0=0, 0x3A0, 0x243, event frames), then stops. | FUN_080026c0, FUN_080030d0 |

## 7. Clock tree (FUN_08005de8 SystemInit, FUN_08005908 SetSysClock)

| Register write | Value | Meaning (RM0008 connectivity line) |
|---|---|---|
| RCC_CR | HSEON, wait HSERDY (timeout 0xFFFF) | HSE on |
| FLASH_ACR | PRFTBE=1, LATENCY=2 | |
| RCC_CFGR | HPRE /1, PPRE2 /1, PPRE1 /2 (\|=0x400) | prescaler table at RAM 0x20000014 = 00 00 00 00 01 02 03 04 01 02 03 04 06 07 08 09 (RAM init) |
| RCC_CFGR2 (0x4002102C) | &=0xFFFEF000, \|=0x00010644 | PREDIV1SRC=PLL2, PLL2MUL=x8, PREDIV2=/5, PREDIV1=/5 |
| RCC_CR | PLL2ON, wait PLL2RDY | |
| RCC_CFGR | PLLSRC=PREDIV1, PLLMUL=x9 (\|=0x1D0000) | |
| RCC_CR | PLLON, wait PLLRDY; SW=PLL, wait SWS=PLL | |
| SCB_VTOR | 0x08001000 | |
| SystemCoreClock | 72 000 000 (RW data, E); HSE_VALUE constant 25 000 000 at 0x0800584C (8 000 000 at 0x08005848); RCC_GetClocksFreq FUN_080056cc @0x080056cc uses 25 000 000 | |
| Derived | HSE 25 MHz -> PLL2 40 MHz -> PREDIV1 8 MHz -> PLL 72 MHz; HCLK 72, PCLK2 72, PCLK1 36 MHz. The HSE crystal frequency: UNKNOWN (the code assumes 25 MHz) | |
| ADC clock | no write to CFGR.ADCPRE (cleared in SystemInit) -> PCLK2/2 = 36 MHz | |

## 8. CAN controllers (E: register state after FUN_080029e0)

| Item | CAN1 (0x40006400) | CAN2 (0x40006800) |
|---|---|---|
| MCR | 0x0000004C: TTCM=0, ABOM=1 (auto bus-off recovery), AWUM=0, NART=0 (auto-retransmit on), RFLM=1 (FIFO locked), TXFP=1 (TX order = request order) | same |
| BTR | 0x00140023: SILM=0, LBKM=0 (normal mode), SJW=1 tq, TS1=5 tq, TS2=2 tq, BRP=36 | 0x00140008: same, BRP=9 |
| Bit time | 1+5+2 = 8 tq, sample point 75 % | same |
| Bit rate (PCLK1 36 MHz) | 36e6/(36*8) = 125 000 bit/s | 36e6/(9*8) = 500 000 bit/s |
| IER | 0x02 FMPIE0 | 0x02 FMPIE0 |
| RX path | IRQ20 CAN1_RX0 0x0800219c -> CAN_Receive FIFO0 -> ring 0x2000115c (10 x 20 B) | IRQ64 CAN2_RX0 0x080021e0 -> ring 0x20001228 |
| TX | yes | none |
| Pins | PA11 RX (input pull-up), PA12 TX (AF push-pull 50 MHz); no CAN remap | PB12 RX (input pull-up), PB13 TX (AF push-pull 50 MHz); no remap |
| Clock/reset | RCC_APB1ENR CAN1EN\|CAN2EN; APB1RSTR pulse CAN1RST / CAN2RST before init | |

CAN state machine (FUN_08002f54, task 3 ms): 0 -> PC7,PC9 high, wait 2 ms -> 1 CAN init (FUN_080029e0) -> 2 clear RX rings, PC7,PC9 low, wait 2 ms -> 3 RX dispatch + TX allowed -> 4 (stop; PC7,PC9 high). FUN_080029c0 sets state 4 at sleep entry; FUN_080029d4 sets state 0 at wake.

### 8a. Filters (FUN_0800225c; FMR only FINIT toggled; CAN2SB not written -> reset value 14)

All banks: identifier-list mode, 16-bit scale, FIFO0, active; the 16-bit entries are StdId<<5 with IDE=0, RTR=0.

| Bank | Bus | IDs |
|---|---|---|
| 0 | CAN1 | 0x122 0x1C0 0x22D 0x232 |
| 1 | CAN1 | 0x24E 0x252 0x2C2 0x2D0 |
| 2 | CAN1 | 0x2F0 0x2F2 0x2FA 0x30A |
| 3 | CAN1 | 0x30E 0x318 0x31E 0x322 |
| 4 | CAN1 | 0x32A 0x332 0x339 0x340 |
| 5 | CAN1 | 0x34A 0x34E 0x371 0x37A |
| 6 | CAN1 | 0x38F 0x398 0x3B2 0x3C9 |
| 7 | CAN1 | 0x3DE 0x2F8 0x401 0x412 |
| 8 | CAN1 | 0x43E 0x7FF 0x401 0x412 |
| 14 | CAN2 | 0x025 0x09D 0x102 0x108 |
| 15 | CAN2 | 0x13D 0x147 0x180 0x1F6 |
| 16 | CAN2 | 0x1F9 0x22F 0x277 0x27D |
| 17 | CAN2 | 0x2A0 0x2E1 0x30F 0x33A |

FM1R = FA1R = 0x0003C1FF, FS1R = 0, FFA1R = 0 (E).

## 9. GPIO (FUN_08003d88 init/wake, FUN_080029e0, FUN_08006084, FUN_0800156c, FUN_08003f9c sleep)

| Pin | Mode | Function evidence | Ev |
|---|---|---|---|
| PA4, PA5, PA6, PA7 | analog | ADC1 ch4, ch5, ch6, ch7 | D,A |
| PC0 | analog | ADC1 ch10 | D,A |
| PA9 | AF open-drain 50 MHz (AF PP in FUN_08003d88, re-set AF OD in FUN_08006084) | USART1 TX | D |
| PA10 | input floating | USART1 RX | D |
| PA11 / PA12 | input PU / AF PP | CAN1 RX / TX; PA11 is also a wake input that the sleep loop polls | D,E |
| PB12 / PB13 | input PU / AF PP | CAN2 RX / TX | D,E |
| PC7, PC9 | output PP | high in CAN state 0/1/4, low from state 2 (FUN_08006530 -> FUN_08004250/FUN_08004270); the transceiver part and the polarity semantics are UNKNOWN | D |
| PC5 | output PP | = g_state (0x122 D0!=0), 100 ms task FUN_080041b8; low before the IWDG-reset loop in FUN_0800b7f0 | D |
| PB1 | output PP | = 0x2000133f: CAN1 0x332 (D1&0x7F)==0x52 | D |
| PC4 | output PP | = 0x20001341: CAN1 0x2FA D2!=0 | D |
| PA15 | output PP (JTAG disabled) | = 0x20001365: CAN1 0x30E (D2&3)!=0; forced low when g_state==0 | D |
| PD2 | output PP | high if 0x20001377==4 or 0x20001376==4 (0x376 from CAN1 0x34E); low when g_state==0 | D |
| PC12 | output PP | = 0x200013c3: CAN1 0x340 D5 bit3; low when g_state==0 | D |
| PC10 | output PP | = 0x200013c6: CAN1 0x332 D5 bit1; low when g_state==0 | D |
| PB3 | output PP (JTAG disabled) | = 0x200013c2: CAN1 0x340 D4 bit4; low when g_state==0 | D |
| PC11 | output PP | = 0x200013c7: CAN1 0x30A D0 bit5; low when g_state==0 | D |
| PC1 | input pull-up | A falling edge toggles the keep-awake flag 0x2000134e (FUN_080041b8); low level = wake in the sleep loop (sets 0x2000134e=1) | D |
| PC2 | output PP | = 0x2000134e (FUN_080047e8) | D |
| PB6, PB7 | output open-drain | bit-banged I2C: PB6 SCL, PB7 SDA (read via IDR). Devices: write addr 0xEA (register table 0x5F0 bytes from RAM 0x20000090, FUN_08003898; periodic FUN_08003584 5000 ms). FUN_080034a8 (task, delay 200 ms, period 35 ms; only when 0x20001344 != 0, set by CAN1 0x7FF) does one step of a 10-step sequence (step u8 @0x200007e0) for each run. Steps 0, 1, 3, 4, 5, 6: FUN_08004478 writes RAM blocks 0x20000784 (6 B), 0x2000078a (21 B), 0x2000079f (13 B), 0x200007ac (13 B), 0x20000784, 0x2000078a. Step 2: FUN_08004318 reads addr 0xBC reg 0x42, 11 bytes. Steps 7-9: no bus access. Device identity: UNKNOWN | D |
| PB4 | output PP (JTAG disabled) | low at init/sleep; high in FUN_08003200 (one-shot 400 ms after init; re-armed 4000 ms by 0x122 (D0&7)==5 and key 0x4302) before the I2C 0xEA table load | D |
| PB0, PB2, PB14 | output PP | set high at init, low in sleep; no other writer was found | D |
| PB15, PB10 | output PP | set low at init/sleep; no other writer was found | D |
| PB11 | output open-drain | set low at init/sleep; no other writer was found | D |
| PB9 | - | set to analog in FUN_08003f9c (sleep) only | D |
| AFIO MAPR | SWJ_CFG = JTAG disabled, SWD enabled (GPIO_PinRemapConfig 0x00300200) | FUN_08003d88 -> FUN_08003c80 | D |

USART1 configuration: uart_out_events.md §1. USART3: clock enable bit and IRQ39 enabled in NVIC; no USART3 init was found; the IRQ handler is an empty stub.

ADC1 (FUN_0800156c): scan + continuous, software trigger, right-aligned, 5 conversions: rank1 ch4, rank2 ch5, rank3 ch6, rank4 ch7, rank5 ch10, all 55.5 cycles; DMA1 channel 1 circular, ADC1_DR -> RAM 0x200012f4 (5 x u16), half-word, memory increment, priority high; the calibration runs at init.

NVIC (FUN_08004eb4): priority group 2; IRQ37 USART1 (0/0), IRQ39 USART3 (1/1), IRQ20 CAN1_RX0 (1/0), IRQ64 CAN2_RX0 (1/0), IRQ29 TIM3 (2/2; the handler is empty, no TIM3 init was found). EXTI: no configuration was found; the EXTI vectors are empty stubs.

## 10. Scheduler tasks (FUN_08004d88; FUN_08004f50(fn, initial delay ms, period ms))

The scheduler tasks (function, delay, period) are in uart_out_events.md §7.

## 11. IWDG / sleep / wake

| Item | Value | Function | Ev |
|---|---|---|---|
| IWDG | configuration, timeout, refresh (feed) sites: uart_out_events.md §1 | FUN_0800454c(0x270), FUN_080044e8 | D |
| Bus-idle timer | 0x20001354 +1/ms; reset to 0 on each CAN1 frame that passes the filters (CAN2 frames do not reset it) | FUN_080030d0, can_rx_dispatch 0x08006564 | D |
| Sleep condition | FUN_080068d0 false = (0x20001354 >= 3000) and (0x2000134e == 0) | | D |
| Sleep sequence | states 0->1->2 (100 ms each) -> 3 wait idle -> 4 idle must persist 5000 ms -> 5 +100 ms -> CAN state 4 (PC7/PC9 high, no TX/RX) -> 6 +100 ms -> FUN_080068f0(0): USART1/USART3/ADC off, GPIO outputs low, PA9/PA10/PB0/PB9 analog, g_state=0; FUN_0800694c(0): USART1/USART2-5/ADC/DMA/APB2-bit25 clocks off, SYSCLK = HSI, PLL/PLL2/HSE off, flash latency 0, HCLK = SYSCLK/16 (500 kHz) | FUN_080054dc | D |
| Low-power mode | none: no WFI/WFE/STOP/STANDBY, no PWR register access; a busy-poll loop with IWDG refresh | FUN_080054dc state 6 | D,A |
| Wake sources | PA11 (CAN1 RX pin) reads low, or PC1 reads low (also sets 0x2000134e=1, 0x2000134f=0) | FUN_080054dc | D |
| Wake sequence | FUN_0800694c(1) sets the clocks back to 72 MHz; FUN_080068f0(1) GPIO/USART1/ADC re-init; CAN state 0 (full CAN re-init); g_state stays 0 until 0x122 D0!=0 | | D |
| Total bus-silent time to sleep | >= 3000 + 5000 + 100 + 100 ms after the last filtered CAN1 frame (8.2 s) | | D |
| CAN controller sleep / AWUM | not used (MCR.SLEEP never requested, AWUM=0) | | D,E |

## 12. MCU identification evidence

| Evidence | Value | Ev |
|---|---|---|
| Vector table | 84 entries; IRQ43-49 slots = 0; CAN2_TX/RX0/RX1/SCE at IRQ63-66, OTG_FS IRQ67 positions occupied (IRQ64 = CAN2 RX0 handler) | A |
| RCC_CFGR2 0x4002102C, CR.PLL2ON/PLL2RDY | written/polled | D |
| Dual bxCAN with shared filter block at 0x40006600 | yes | D |
| Flash page size | 2 KB pages (erase loop step 0x800 at 0x08010000..0x0801F800) | D |
| Highest flash address used | 0x0801FFFF (pages up to 0x0801F800; flags at 0x0801F800 = 0x55AA, 0x0801F804) -> flash >= 128 KB; the bootloader 0x08000000-0x08000FFF is not in the file | D |
| RCC_APB2ENR bit 25 | cleared/set in FUN_0800694c (no peripheral at that bit in RM0008) | D |
| DBGMCU_IDCODE 0xE0042000 | no literal / no read | A (literal search) |
| Flash size register 0x1FFFF7E0, UID 0x1FFFF7E8 | no literal / no read | A (literal search) |
| Vendor-specific registers | none identified | A |
| Part number | From the image: UNKNOWN (the register usage matches the STM32F105/F107 connectivity line or a compatible device). Board marking: STM32F105RBT6 on board YD-603 (../../../../hardware/aucar_bench/README.md:114). This chip runs this image: INFERENCE (class match) | marking-read |
