# CAN RX handler signal map — simplecanupdate_dec_minus1.bin (base 0x08001000)

Sources: ghidra/fn/*.c (Ghidra 12.2), the r2 disassembly of the same image, and the RX tables dumped from the binary.
[WEB] = community JL references (jl-ihs.dbc, jl-c.dbc, JL CAN spreadsheet s.csv). These references are not verified on this vehicle. This file gives them as names only and does not use them for meaning. The physical meaning of any signal is UNKNOWN from the code. Only the RAM/UART routing is determinable from the code.

## Notation
| Item | Meaning |
|---|---|
| D[n] | CanRxMsg.Data[n] = param_1+0x0B+n (verified: CAN_Receive @0x0800248a writes RDLR byte 0 to +0x0B, fn/0800248a_CAN_Receive.c) |
| D[n].bK | bit K of D[n], K=0 is the LSB |
| BE16(D[a],D[b]) | (D[a]<<8)\|D[b] |
| post(q,c,a) | FUN_08005140(q,c,a): enqueue {cmd c, arg a} into queue q, with de-duplication |
| on change | The handler posts only when the new value is different from the RAM variable. The handler updates the RAM variable in the same branch. |
| DLC/RTR | No handler reads DLC (+0x0A) or RTR (+0x09). |
| StdId/ExtId | The dispatcher compares the table ID with StdId if IDE(+0x08)==0, else with ExtId (can_rx_dispatch @08006564). |

## Dispatch
| Item | Value | Evidence |
|---|---|---|
| CAN1 RX ISR | CAN1_RX0_IRQ @0800219c, CAN_Receive(CAN1) into ring 0x2000115c, 10 x 0x14 B, write idx 0x20001224 | fn/0800219c |
| CAN2 RX ISR | CAN2_RX0_IRQ @080021e0, ring 0x20001228, 10 x 0x14 B, write idx 0x200012f0 | fn/080021e0 |
| Dispatcher | can_rx_dispatch @08006564. It does a linear search of the {u32 id, u32 fn} table. It calls the first match with &ring[i]. It drops the frames that do not match. | fn/08006564 |
| CAN1 table | 0x0800c11c, 34 entries | binary dump |
| CAN2 table | 0x0800c22c, 16 entries | binary dump |
| Dispatcher schedule | FUN_08002f54 (state 3 -> can_rx_dispatch), registered as a SW timer with reload 3 ticks | FUN_08004d88: FUN_08004f50(0x8002f55,0,3) |
| Tick | SysTick reload = DAT_20000000/1000 - 1 (FUN_08005d58(1000)). SysTick_Handler @08005de0 -> FUN_0800533c decrements the SW timers. | all.c:3764, fn/08005d58, fn/0800533c |

### CAN2 table: shared handler entries (Ghidra names only one ID per function)
| CAN2 ID | Handler addr | Ghidra name |
|---|---|---|
| 0x025 | 0x080097c4 | CAN2rx_108 |
| 0x09D | 0x0800942a | CAN2rx_22F (stub, bx lr) |
| 0x102 | 0x0800817c | CAN2rx_102 (stub) |
| 0x108 | 0x080097c4 | CAN2rx_108 |
| 0x13D | 0x08009030 | CAN2rx_2A0 |
| 0x147 | 0x0800849c | CAN2rx_2E1 |
| 0x180 | 0x08008ab8 | CAN2rx_180 |
| 0x1F6 | 0x0800932c | CAN2rx_1F6 |
| 0x1F9 | 0x080090ac | CAN2rx_1F9 |
| 0x22F | 0x0800942a | CAN2rx_22F (stub) |
| 0x277 | 0x08008f6c | CAN2rx_277 |
| 0x27D | 0x080085d4 | CAN2rx_30F |
| 0x2A0 | 0x08009030 | CAN2rx_2A0 |
| 0x2E1 | 0x0800849c | CAN2rx_2E1 |
| 0x30F | 0x080085d4 | CAN2rx_30F |
| 0x33A | 0x08009110 | CAN2rx_33A |
The handlers do not read StdId. The ID pairs that share a handler write the same RAM variables (025/108, 13D/2A0, 147/2E1, 27D/30F).

CAN1 table: each ID has one handler. The addresses agree with the CAN1rx_XXX names (0x122 08007e58 ... 0x7FF 080097a8).

## Event queues and consumers
| Item | Value | Evidence |
|---|---|---|
| Queue layout | base 0x200007e4 + q*0xA2: u8 wr(bit7=full), u8 rd, 40 x {u8 cmd, u8 pad, u16 arg} | FUN_08005140 @08005140 |
| FUN_08005140(q,c,a) | Scans the pending entries. Returns if {c,a} is already in the queue. Else, appends {c,a}. | fn/08005140 |
| FUN_08005238(q,c,a) | Appends without de-dup. | fn/08005238 |
| Queue 1 consumer | FUN_08003950 (SW timer reload 0x23): dequeues q1; if cmd<0x15, calls table 0x0800c0a8[cmd](arg) | fn/08003950 |
| Queue 0 consumer | FUN_080026c0 (SW timer reload 0xF): if FUN_08002fd8()==3 and DAT_20001358<0x1389, dequeues q0; if 0<cmd<0x1A, calls table 0x0800c35c[cmd](arg) | fn/080026c0 |

### Queue 1 cmd -> consumer -> UART (USART1, uart_send_packet @08009da0)
The queue 1 table (cmd -> consumer -> UART CMD, LEN, payload) is in uart_out_events.md §4.2 and §5.

### Queue 0 cmds used by RX handlers
| q0 cmd | Consumer | Action |
|---|---|---|
| 2 | FUN_08006e84 | CAN_Transmit(CAN1, &0x200014e4); 0x200014e4 init StdId=0x43C, DLC 8, Data @0x200014ef |
| 3 | FUN_08007bd0 | CAN_Transmit(CAN1, &0x200014f8); 0x200014f8 init StdId=0x43F, DLC 8, Data @0x20001503 |
Evidence: table 0x0800c35c; all.c:1538-1560 (init), all.c:5975, 6806.

## Shared helpers called by handlers
| Function | Called by | Behaviour |
|---|---|---|
| FUN_08005140 @08005140 | all posting handlers | enqueue with de-dup (see above) |
| FUN_08005238 @08005238 | 0x401, 0x43E, FUN_08004750 | enqueue without de-dup |
| FUN_08004750 @08004750 (slot,code) | 0x22D, 0x318 (slot 5), FUN_080067f0 | if slot<6 and code<0xEC: if code!=0 slot.code=code; edge=(!pressed_prev && code!=0); pressed=(code!=0); on edge: slot.state=1, slot.hold=0, FUN_08005238(1,1,(code<<8)\|1) |
| Key slot record | slot n @0x200012fe+n*10 | +0 u8 code, +1 u8 state, +2 u16 hold counter (0x20001300), +4 u16 edge (0x20001302), +6 u16 pressed (0x20001304). Slot 5 = 0x20001330..0x20001339 |
| FUN_08004978 @08004978 | FUN_08005dc8 (SW timer reload 1) | hold counter++ for each pressed slot |
| FUN_0800672c @0800672c | FUN_080047e8 (SW timer reload 0x1E) | first pressed slot with hold>=0x4B1: hold-=100, state=2, FUN_08005238(1,1,(code<<8)\|2); first non-pressed slot with state!=0: state=0, hold=0, FUN_08005238(1,1,code<<8) |
| FUN_080049b4 @080049b4 | FUN_080053cc, FUN_080068f0 | Clears all 6 key slots and 0x2000003b-3e. |
| FUN_08004f50 @08004f50 (fn,delay,reload) | 0x122, 0x401 | Adds a SW timer into table 0x200009cc (20 x 16 B {fn, count, reload, pending}). reload 0 = one-shot (FUN_08004fb4 removes it after the run). |
| FUN_08004ff4 @08004ff4 (fn) | 0x122 | Removes a SW timer by fn. |

Key event to UART: q1 cmd 1 arg (code<<8)\|action -> FUN_0800b7f0 -> UART 0x20 payload {code, action}; action 1 = edge from FUN_08004750, 2 = repeat from FUN_0800672c, 0 = from FUN_0800672c after pressed is cleared.

## CAN1 handlers

| Bus | ID | Handler | Extraction (conditions) | Destination | Event | [WEB] |
|---|---|---|---|---|---|---|
| CAN1 | 0x122 | CAN1rx_122 @08007e58 | D[0]!=0 -> 1 else 0 | 0x2000133c u8 (g_state) | none | sheet IHS 0x122 "IGNITION SWITCH COMMANDS" |
| CAN1 | 0x122 | CAN1rx_122 @08007e58 | D[0]==0 | 0x20001356 u16 := 0 | none | |
| CAN1 | 0x122 | CAN1rx_122 @08007e58 | D[0].b2 | 0x2000133d u8 | none | |
| CAN1 | 0x122 | CAN1rx_122 @08007e58 | (D[0]&7)==5 -> 1 else 0; rising edge (prev 0x2000133e==0): FUN_08004ff4(0x08003201), FUN_08004f50(0x08003201,4000,0) | 0x2000133e u8 | one-shot SW timer 4000 ticks -> FUN_08003200 (FUN_08003d26(GPIOB,0x10), writes constants 0x20001408-0x2000143e, starts timer 0x08003899) | |
| CAN1 | 0x1C0 | CAN1rx_1C0 @08009078 | D[3].b7 | 0x200013aa u8 | on change post(1,0x0B,0x30) | sheet "REMOTE CONTROL COMMANDS"; jl-c.dbc 0x1C0 "Constant" |
| CAN1 | 0x22D | CAN1rx_22D @08009664 | see 0x22D decode table | 0x20000039 u8 (last code) | FUN_08004750(5,code) on change | sheet IHS "STEERING WHEEL BUTTONS FOR AUDIO CONTROLS (unverified / incomplete)" |
| CAN1 | 0x232 | CAN1rx_232 @08008350 | D[1] | 0x2000146f u8 | on change post(1,0x11,0x10) | sheet IHS "AXLE DISTANCE TRAVELED UNKNOWN TEMPERATURE" |
| CAN1 | 0x24E | CAN1rx_24E @08007cd8 | D[2].b0: 0->1, 1->2 | 0x200013c8 u8 | on change post(1,0x0B,0xD1) | sheet IHS "FRONT AXLE FORCE SENSORS?" |
| CAN1 | 0x24E | CAN1rx_24E @08007cd8 | D[6]<0xB5 -> D[6]+0x50, else 0xB4 | 0x20001458 u16 | on change post(1,0x10,0x19) | |
| CAN1 | 0x24E | CAN1rx_24E @08007cd8 | D[7]<0xB5 -> D[7]+0x50, else 0xB4 | 0x20001456 u16 | on change post(1,0x10,0x18) | |
| CAN1 | 0x252 | CAN1rx_252 @08008180 | W=BE16(D[2],D[3]) raw | 0x2000138a u16 | none | sheet IHS "REAR AXLE FORCE SENSORS?" |
| CAN1 | 0x252 | CAN1rx_252 @08008180 | W<=0x1000: M=0x1000-W, dir=2; W>0x1000: M=W-0x1000, dir=1; M<0x20: dir=0 | 0x2000144a u8 | none (FUN_0800ba68 case 0x10 reads it) | |
| CAN1 | 0x252 | CAN1rx_252 @08008180 | M -> step 0..0x22 via 0x252 band table; M>=0x500 -> (u8)M | 0x2000144b u8 | on change post(1,0x10,0x10) | |
| CAN1 | 0x2C2 | CAN1rx_2C2 @0800994c | D[2] | 0x20001471 u8 | on change post(1,0x11,0x10) | jl-ihs.dbc 0x2C2 "Battery"; sheet IHS "AUX BATTERY VOLTAGE AND UNKNOWN BYTE" |
| CAN1 | 0x2D0 | CAN1rx_2D0 @08009608 | D[1]&3 | 0x2000139c u8 | on change post(1,0x0B,0xA0) | not listed |
| CAN1 | 0x2F0 | CAN1rx_2F0 @08009974 | D[0].b0 | 0x200013a9 u8 | on change post(1,0x0B,0x30) | not listed |
| CAN1 | 0x2F0 | CAN1rx_2F0 @08009974 | D[0].b1 | 0x200013ad u8 | on change post(1,0x0B,0x40) | |
| CAN1 | 0x2F2 | CAN1rx_2F2 @0800956c | D[0].b4 | 0x2000139e u8 | on change post(1,0x0B,0xA0) | jl-c.dbc 0x2F2 "Unknown"; sheet C 0x2F2 "possibly Oil Temp / Fuel Economy -or- unknown" |
| CAN1 | 0x2F8 | CAN1rx_2F8 @0800921c | the full handler is skipped if 0x2000134d!=0 | - | - | sheet IHS "UNKNOWN CONSTANT" |
| CAN1 | 0x2F8 | CAN1rx_2F8 @0800921c | D[0]&0xF; 0xF -> 0 | 0x20001380 u8 | see the last 0x2F8 row | |
| CAN1 | 0x2F8 | CAN1rx_2F8 @0800921c | the condition is D[0]>>4 < 0xF; the stored value = D[0]&0xF (r2 @0800924c-0800925a); else 0 | 0x20001383 u8 | | |
| CAN1 | 0x2F8 | CAN1rx_2F8 @0800921c | D[1]&0xF; 0xF -> 0 | 0x20001384 u8 | | |
| CAN1 | 0x2F8 | CAN1rx_2F8 @0800921c | D[1]>>4; 0xF -> 0 | 0x20001387 u8 | | |
| CAN1 | 0x2F8 | CAN1rx_2F8 @0800921c | D[2]&0xF -> 0x20001381 and 0x20001382; if 0xF: 0x20001381=0x20001380, 0x20001382=0x20001383 | 0x20001381 u8, 0x20001382 u8 | | |
| CAN1 | 0x2F8 | CAN1rx_2F8 @0800921c | D[2]>>4 -> 0x20001385 and 0x20001386; if 0xF: 0x20001385=0x20001384, 0x20001386=0x20001387 | 0x20001385 u8, 0x20001386 u8 | if 0x2000133f!=0: post(1,4,0), post(1,3,0) for each frame (no check for change) | |
| CAN1 | 0x2FA | CAN1rx_2FA @0800897c | see the 0x2FA decode table | | | sheet IHS "LIGHTS / LOCKS / DOORS" |
| CAN1 | 0x30A | CAN1rx_30A @0800885c | D[3] | 0x2000146e u8 | on change post(1,0x11,0x10) | jl-ihs.dbc 0x30A "Temperatures"; sheet IHS "TEMPERATURES" |
| CAN1 | 0x30A | CAN1rx_30A @0800885c | D[0].b2 | 0x2000139d u8 | on change post(1,0x0B,0xA0) | |
| CAN1 | 0x30A | CAN1rx_30A @0800885c | D[0].b5 | 0x200013c7 u8 | none | |
| CAN1 | 0x30A | CAN1rx_30A @0800885c | D[1].b6 | 0x200013b1 u8 | on change post(1,0x0B,0xD0) | |
| CAN1 | 0x30A | CAN1rx_30A @0800885c | D[1].b7 | 0x200013b9 u8 | on change post(1,0x0B,0xD0) | |
| CAN1 | 0x30A | CAN1rx_30A @0800885c | NOT D[6].b2 (1 when the bit is clear) | 0x200013c4 u8 | none | |
| CAN1 | 0x30E | CAN1rx_30E @08007ec0 | (D[2]&3)!=0 | 0x20001365 u8 | on change post(1,2,0) | sheet IHS "UNKNOWN" |
| CAN1 | 0x30E | CAN1rx_30E @08007ec0 | (D[0]&0x30)!=0 | 0x20001367 u8 | on change post(1,2,0) | |
| CAN1 | 0x30E | CAN1rx_30E @08007ec0 | D[0].b0 | 0x20001369 u8 | on change post(1,2,0) | |
| CAN1 | 0x30E | CAN1rx_30E @08007ec0 | D[0].b2; only if 0x2000134b==0 | 0x20001368 u8 | on change post(1,2,0) | |
| CAN1 | 0x30E | CAN1rx_30E @08007ec0 | D[2].b6; only if 0x2000134b==0 | 0x20001375 u8 | on change post(1,2,0) | |
| CAN1 | 0x30E | CAN1rx_30E @08007ec0 | D[0].b6; only if 0x2000134b==0 | 0x20001366 u8 | on change post(1,2,0) | |
| CAN1 | 0x318 | CAN1rx_318 @08009710 | see the 0x318 decode table | 0x2000003a u8 (last code) | FUN_08004750(5,code) on change | jl-ihs.dbc/jl-c.dbc "SteeringWheelButtons"; sheet "STEERING WHEEL CONTROLS" |
| CAN1 | 0x31E | CAN1rx_31E @08008378 | D[0]&3 (mapping 0->0,1->1,2->2,3->3) | 0x2000137b u8 | on change post(1,2,0) | sheet IHS "UNKNOWN CONSTANT" |
| CAN1 | 0x31E | CAN1rx_31E @08008378 | D[1]&3 | 0x2000137c u8 | on change post(1,2,0) | |
| CAN1 | 0x31E | CAN1rx_31E @08008378 | (D[0]>>2)&3 | 0x2000137d u8 | on change post(1,2,0) | |
| CAN1 | 0x31E | CAN1rx_31E @08008378 | (D[1]>>2)&3 | 0x2000137e u8 | on change post(1,2,0) | |
| CAN1 | 0x31E | CAN1rx_31E @08008378 | D[1]>>6 | 0x200013ac u8 | on change post(1,0x0B,0x90) | |
| CAN1 | 0x31E | CAN1rx_31E @08008378 | (D[0]&0xB0)!=0 | 0x2000137f u8 | on change post(1,2,0) | |
| CAN1 | 0x322 | CAN1rx_322 @080095a0 | V=BE16(D[0],D[1]); D[0].b7=1 -> V=0 | 0x20001350 u16 | store+post(1,7,0) when (old&0xFFF0)!=(V&0xFFF0) or (old!=0 and V==0) | jl-ihs.dbc 0x322 "RpmSpeed" (Rpm 7\|16, Speed 23\|16); sheet "ENGINE RPMs AND VEHICLE ACTUAL MPH" |
| CAN1 | 0x322 | CAN1rx_322 @080095a0 | BE16(D[2],D[3])>>7 (9 bits, ubfx 7,9 @080095e6) | 0x20001352 u16 | on change post(1,7,0) | |
| CAN1 | 0x32A | CAN1rx_32A @08009878 | D[2].b1 | 0x2000139a u8 | on change post(1,0x0B,0xA0) | jl-ihs.dbc 0x32A "MeasurementUnits"; sheet "UNITS OF MEASUREMENT" |
| CAN1 | 0x32A | CAN1rx_32A @08009878 | D[4]&0x60: 0x00->0, 0x20->1, 0x40->2, 0x60-> the value of D[2].b1 (register reuse, r2 @080098a6-080098cc) | 0x20001392 u8 | on change post(1,0x0B,0xA1) | |
| CAN1 | 0x32A | CAN1rx_32A @08009878 | D[5].b1 | 0x2000139b u8 | on change post(1,0x0B,0xA1) | |
| CAN1 | 0x32A | CAN1rx_32A @08009878 | D[1].b6 | 0x200013c5 u8 | none | |
| CAN1 | 0x32A | CAN1rx_32A @08009878 | (D[0]&0xF0)>=0xC0 | 0x200013eb u8 | none | |
| CAN1 | 0x332 | CAN1rx_332 @08008ae0 | (D[1]&0x7F)==0x52 -> 1 else 0; a rising edge posts | 0x2000133f u8 | on a rising edge post(1,6,0xD0) | sheet IHS "HVAC FAN STATUS / Outside Temp"; jl-c.dbc 0x332 "Constant" |
| CAN1 | 0x332 | CAN1rx_332 @08008ae0 | D[5]&0x38: 0x08->0, 0x10->1, 0x20->2, other->0 | 0x20001393 u8 | on change post(1,0x0B,0) | |
| CAN1 | 0x332 | CAN1rx_332 @08008ae0 | D[2]&0x38: 0x18->(1,0) 0x28->(3,1) 0x30->(4,1) 0x20->(0,0) 0x08->(2,1) 0x10->(6,1) other->(unchanged,0); tuple = (0x2000144d, 0x20001478) | 0x2000144d u8, 0x20001478 u8 | 0x2000144d on change post(1,0x10,0x12) | |
| CAN1 | 0x332 | CAN1rx_332 @08008ae0 | D[5].b2 | 0x20001399 u8 | on change post(1,0x0B,1) (arg r2=1 @08008c1e) | |
| CAN1 | 0x332 | CAN1rx_332 @08008ae0 | D[0].b4 | 0x200013bc u8 | on change post(1,0x0B,0xA0) | |
| CAN1 | 0x332 | CAN1rx_332 @08008ae0 | D[3].b4 | 0x200013b0 u8 | on change post(1,0x0B,0xD0) | |
| CAN1 | 0x332 | CAN1rx_332 @08008ae0 | D[3].b1 | 0x200013b2 u8 | on change post(1,0x0B,0xD0) | |
| CAN1 | 0x332 | CAN1rx_332 @08008ae0 | D[3].b3 | 0x200013b3 u8 | on change post(1,0x0B,0xD0) | |
| CAN1 | 0x332 | CAN1rx_332 @08008ae0 | D[0]&3 | 0x200013c0 u8 | on change post(1,0x0B,0x50) | |
| CAN1 | 0x332 | CAN1rx_332 @08008ae0 | D[5].b1 | 0x200013c6 u8 | none | |
| CAN1 | 0x339 | CAN1rx_339 @08009428 | stub (bx lr) | - | - | sheet IHS "UNKNOWN CONSTANT" |
| CAN1 | 0x340 | CAN1rx_340 @080086b8 | D[2]&0xF: 0xD->(1,1,0) 0xB->(2,2,0) 0x0->(3,3,0) n=1..7->(n+4,4,n) other->(0,0,0); tuple = (0x20000038, 0x20001450, 0x20001451) | 0x20000038 u8, 0x20001450 u8, 0x20001451 u8 | 0x20000038 on change post(1,0x10,0x16) | jl-ihs.dbc 0x340 "GearSpeed" (Gear 23\|8); sheet "VEHICLE ADJUSTED SPEED / GEAR (AUTO)" |
| CAN1 | 0x340 | CAN1rx_340 @080086b8 | D[4].b3 | 0x200013af u8 | on change post(1,0x0B,0xD0) | |
| CAN1 | 0x340 | CAN1rx_340 @080086b8 | D[4].b4 | 0x200013c2 u8 | none | |
| CAN1 | 0x340 | CAN1rx_340 @080086b8 | D[5].b3 | 0x200013c3 u8 | none | |
| CAN1 | 0x34A | CAN1rx_34A @08009844 | D[0].b7 | 0x200013ab u8 | on change post(1,0x0B,0x30) | not listed |
| CAN1 | 0x34E | CAN1rx_34E @08007fc8 | the full handler is skipped if 0x2000134b!=0 | - | - | sheet IHS "UNKNOWN REMOTE START?" |
| CAN1 | 0x34E | CAN1rx_34E @08007fc8 | (D[5]&0xF)==7 -> 0x2000134b=1, the handler ignores the rest of the frame | 0x2000134b u8 (latched; only FUN_0800312c clears it) | post(1,0x13,1) (r2 @08007fe6) | |
| CAN1 | 0x34E | CAN1rx_34E @08007fc8 | D[4]&7 | 0x2000136a u8 | on change post(1,2,0) | |
| CAN1 | 0x34E | CAN1rx_34E @08007fc8 | D[1]<0x7F: 0x20001346=1, 0x2000136c=D[1]; else 0x20001346=0, 0x2000136c=D[0], 0x2000136e=D[2] | 0x20001346 u8, 0x2000136c u8, 0x2000136e u8 | 0x2000136c / 0x2000136e each on change post(1,2,0) | |
| CAN1 | 0x34E | CAN1rx_34E @08007fc8 | D[5]&0x0E: 8->(0;1,0,0) 4->(2;0,1,0) 6->(1;1,1,0) 2->(3;0,1,1) 0->(4;0,0,1) other->(5;0,0,0); tuple = (0x20001376; 0x20001372,0x20001373,0x20001371) | 0x20001376 u8, 0x20001371-73 u8 | 0x20001376 on change post(1,2,0) | |
| CAN1 | 0x371 | CAN1rx_371 @08009634 | D[0].b0 | 0x2000144c u8 | on change post(1,0x10,0x11) | jl-c.dbc/sheet C 0x371 "SwayBar" / "SWAY BAR CONNECT STATUS" |
| CAN1 | 0x37A | CAN1rx_37A @0800942c | D[2]&7 | 0x200013e2 u8 | on change post(1,0x0C,0) | not listed |
| CAN1 | 0x37A | CAN1rx_37A @0800942c | D[0]&0x7F; on change also: 0x14<=v<=0x24 -> 0x200013e9=1; 0x3C<=v<=0x54 -> 0x200013e9=0 | 0x200013e3 u8, 0x200013e9 u8 | on change post(1,0x0C,0) | |
| CAN1 | 0x37A | CAN1rx_37A @0800942c | D[3]&6: 4->(0;1,0) 0->(2;0,1) 2->(1;1,1) 6->(0;1,0); tuple = (0x200013ea; 0x200013e5,0x200013e6); 0x200013e4:=0 | 0x200013ea u8, 0x200013e4-e6 u8 | 0x200013ea on change post(1,0x0C,0) | |
| CAN1 | 0x37A | CAN1rx_37A @0800942c | D[4].b0 | 0x200013e1 u8 | on change post(1,0x0C,0) | |
| CAN1 | 0x37A | CAN1rx_37A @0800942c | D[0].b7 | 0x200013e8 u8 | on change post(1,0x0C,0) | |
| CAN1 | 0x38F | CAN1rx_38F @08009818 | D[0]&7 | 0x200013bf u8 | on change post(1,0x0B,0x50) | not listed |
| CAN1 | 0x398 | CAN1rx_398 @08008938 | D[5]&0x34: 0x20->0, 0x10->2, other->1 | 0x20001474 u8 | on change post(1,0x12,0x10) | sheet IHS "UNKNOWN CONSTANT" |
| CAN1 | 0x3B2 | CAN1rx_3B2 @08008fd4 | (D[0]&0xF)!=0 | 0x200013b4 u8 | on change post(1,0x0B,0x20) | sheet IHS "UNKNOWN" |
| CAN1 | 0x3B2 | CAN1rx_3B2 @08008fd4 | D[0].b6 | 0x200013b5 u8 | on change post(1,0x0B,0x20) | |
| CAN1 | 0x3C9 | CAN1rx_3C9 @08008138 | D[0] | 0x2000136f u8 | on change post(1,0x0A,0) (the consumer is a stub) | sheet "UNKNOWN" |
| CAN1 | 0x3C9 | CAN1rx_3C9 @08008138 | D[1] | 0x20001370 u8 | on change post(1,0x0A,0) | |
| CAN1 | 0x3DE | CAN1rx_3DE @08008d08 | D[6].b0 | 0x20001348 u8 | none | sheet IHS "UNKNOWN CONSTANT" |
| CAN1 | 0x3DE | CAN1rx_3DE @08008d08 | D[6].b7 | 0x200013c1 u8 | on change post(1,0x0B,0xA0) | |
| CAN1 | 0x3DE | CAN1rx_3DE @08008d08 | D[2] | 0x200013a0 u8 | on change post(1,0x0B,0x40), post(1,0x0B,0x20) | |
| CAN1 | 0x3DE | CAN1rx_3DE @08008d08 | D[1] | 0x200013a1 u8 | on change post(1,0x0B,0x20) | |
| CAN1 | 0x3DE | CAN1rx_3DE @08008d08 | D[5].b0 | 0x200013a2 u8 | on change post(1,0x0B,0x20) | |
| CAN1 | 0x3DE | CAN1rx_3DE @08008d08 | D[0].b2 | 0x200013a3 u8 | on change post(1,0x0B,0x20) | |
| CAN1 | 0x3DE | CAN1rx_3DE @08008d08 | D[0].b4 | 0x200013a4 u8 | on change post(1,0x0B,0x30) | |
| CAN1 | 0x3DE | CAN1rx_3DE @08008d08 | D[0].b5 | 0x200013a5 u8 | on change post(1,0x0B,0x30) | |
| CAN1 | 0x3DE | CAN1rx_3DE @08008d08 | D[7]&3 | 0x200013a6 u8 | on change post(1,0x0B,0x30) | |
| CAN1 | 0x3DE | CAN1rx_3DE @08008d08 | D[6].b4 | 0x200013a7 u8 | on change post(1,0x0B,0x30) | |
| CAN1 | 0x3DE | CAN1rx_3DE @08008d08 | D[0].b0 | 0x200013a8 u8 | on change post(1,0x0B,0x30) | |
| CAN1 | 0x3DE | CAN1rx_3DE @08008d08 | D[0].b3 | 0x2000139f u8 | on change post(1,0x0B,0x20), post(1,0x0B,0x30) | |
| CAN1 | 0x3DE | CAN1rx_3DE @08008d08 | D[4] | 0x200013ae u8 | on change post(1,0x0B,0x40) | |
| CAN1 | 0x3DE | CAN1rx_3DE @08008d08 | D[0].b7 | 0x200013b6 u8 | on change post(1,0x0B,0xA0) | |
| CAN1 | 0x3DE | CAN1rx_3DE @08008d08 | D[6].b3 | 0x200013b7 u8 | on change post(1,0x0B,0xD0) | |
| CAN1 | 0x3DE | CAN1rx_3DE @08008d08 | D[6].b2 | 0x200013b8 u8 | on change post(1,0x0B,0xD0) | |
| CAN1 | 0x401 | CAN1rx_401 @08007d5c | D[1]==0x01: the handler fills the TX buffers and copies D[0] into Data | 0x200014ef..f6 := {D[0],3C,04,02,00,0B,00,01}; 0x20001503..0a := {D[0],3F,04,02,00,01,00,01} | FUN_08005238(0,2,0) -> TX StdId 0x43C; FUN_08005238(0,3,0) -> TX StdId 0x43F | sheet IHS/C 0x401 "CAN BUS CONTROLLER" |
| CAN1 | 0x401 | CAN1rx_401 @08007d5c | D[1]!=0x01 | SW timer | FUN_08004f50(0x08003015,500,0): one-shot 500 ticks -> FUN_08003014 (if 0x20001345==0: TX 0x43C {FD,3F,04,0F,00,00,00,01} and 0x43F {FD,01,04,0F,00,00,00,01}; else TX 0x43C {FD,3E,04,00,00,00,00,01}) | |
| CAN1 | 0x412 | CAN1rx_412 @08007dfc | stub (bx lr) | - | - | not listed |
| CAN1 | 0x43E | CAN1rx_43E @08007e00 | any frame | 0x20001345 u8 := 1 (only FUN_08003014 reads it) | none | sheet IHS "CAN BUS CONTROLLER" |
| CAN1 | 0x43E | CAN1rx_43E @08007e00 | D[1]!=0x3E | 0x20001503..0a := {FD,01,BF,0F,00,00,00,01} | FUN_08005238(0,3,0) -> TX StdId 0x43F | |
| CAN1 | 0x7FF | CAN1rx_7FF @080097a8 | D[0]==0x35 ('5') and D[1]==0x46 ('F') | 0x20001344 u8 := 1 (FUN_080034a8 reads it, FUN_080054dc clears it) | none | not listed |

### 0x252 band table (CAN1rx_252 @08008180), M = |BE16(D[2],D[3]) - 0x1000|
| M < | step | M < | step | M < | step |
|---|---|---|---|---|---|
| 0x020 | 0 | 0x1C5 | 0x0C | 0x328 | 0x18 |
| 0x043 | 1 | 0x1E4 | 0x0D | 0x348 | 0x19 |
| 0x063 | 2 | 0x207 | 0x0E | 0x368 | 0x1A |
| 0x083 | 3 | 0x226 | 0x0F | 0x389 | 0x1B |
| 0x0A1 | 4 | 0x246 | 0x10 | 0x3A9 | 0x1C |
| 0x0C2 | 5 | 0x266 | 0x11 | 0x3C9 | 0x1D |
| 0x0E2 | 6 | 0x286 | 0x12 | 0x3E8 | 0x1E |
| 0x103 | 7 | 0x2A6 | 0x13 | 0x40A | 0x1F |
| 0x123 | 8 | (0x286 -> 0x14, unreachable) | 0x14 | 0x429 | 0x20 |
| 0x144 | 9 | 0x2C8 | 0x15 | 0x44A | 0x21 |
| 0x165 | 0x0A | 0x2E7 | 0x16 | 0x500 | 0x22 |
| 0x184 | 0x0B | 0x308 | 0x17 | >=0x500 | (u8)M |

### 0x318 decode (CAN1rx_318 @08009710); first matching row wins
| Condition | Code passed to FUN_08004750(5,code) |
|---|---|
| (D[5]&0x0F)==0x0F | 0 (release; posted only if 0x2000003a!=0) |
| D[5].b1 | 0x08 |
| D[5].b0 | 0x09 |
| D[3]==0x10 | 0x03 |
| D[3]==0x20 | 0x04 |
| D[3]==0x04 | 0x01 |
| D[3]==0x08 | 0x02 |
| D[3]==0x40 | 0x12 |
| D[3]==0x01 | 0x07 |
| none of the above | 0 |
Code meaning: UNKNOWN. The firmware forwards the codes without change as UART 0x20 payload[0]. The image has no name table.

### 0x22D decode (CAN1rx_22D @08009664); first matching row wins
| Condition | Code passed to FUN_08004750(5,code) |
|---|---|
| D[2]==0xFF | 0 (release; posted only if 0x20000039!=0) |
| D[2].b6 | 0x03 |
| D[3].b0 | 0x04 |
| D[4].b0 | 0x12 |
| D[2].b0 | 0x01 |
| D[2].b2 | 0x02 |
| D[2].b4 | 0x07 |
| D[3].b4 | 0x09 |
| D[3].b6 | 0x0A |
| D[4].b2 | 0x08 |
| none of the above | 0 |
Code meaning: UNKNOWN. 0x22D and 0x318 use the same key slot 5 (0x20001330) with different last-code bytes 0x20000039 / 0x2000003a.

### 0x2FA decode (CAN1rx_2FA @0800897c)
| Bits | Value mapping | Destination | Event |
|---|---|---|---|
| D[3].b7, D[3].b6 | b7=1 -> 1; b7=0,b6=1 -> 2; both 0 -> 0 | 0x200013c9 u8 | on change post(1,0x0B,0xD1) |
| D[2] | D[2]!=0 | 0x20001341 u8 (flag) | none |
| D[2] | if D[2]!=0: raw D[2] | 0x20001343 u8 (no update when D[2]==0) | on change post(1,8,0) -> UART 0x14 |
| D[0].b0 | bit | 0x2000138c u8 | on change post(1,5,0) -> UART 0x24 |
| D[0].b1 | bit | 0x2000138d u8 | on change post(1,5,0) |
| D[0].b2 | bit | 0x2000138e u8 | on change post(1,5,0) |
| D[0].b3 | bit | 0x2000138f u8 | on change post(1,5,0) |
| D[0].b5 | bit | 0x20001390 u8 | on change post(1,5,0) |
Bit meanings: UNKNOWN (the code does not determine them).

## CAN2 handlers

| Bus | ID | Handler | Extraction (conditions) | Destination | Event | [WEB] |
|---|---|---|---|---|---|---|
| CAN2 | 0x025, 0x108 | 0x080097c4 (CAN2rx_108) | BE16(D[2],D[3]) | 0x20001454 u16 | on change post(1,0x10,0x17) | sheet C 0x025 "ENGINE VARIABLES ... mass air flow sensor?"; jl-c.dbc 0x025 "Unknown"; 0x108 not listed |
| CAN2 | 0x025, 0x108 | 0x080097c4 | BE16(D[0],D[1]) | 0x20001452 u16 | on change post(1,0x10,0x16) | |
| CAN2 | 0x09D, 0x22F | 0x0800942a (CAN2rx_22F) | stub (bx lr) | - | - | sheet C 0x09D "Accelerator Position"; sheet IHS 0x22F "VEHICLE STATUS" |
| CAN2 | 0x102 | 0x0800817c (CAN2rx_102) | stub (bx lr) | - | - | not listed |
| CAN2 | 0x13D, 0x2A0 | 0x08009030 (CAN2rx_2A0) | D[2] | 0x20001472 u8 | on change post(1,0x11,0x10) | sheet C 0x13D "Engine Oil Temp / Pressure / Unknown"; 0x2A0 not listed |
| CAN2 | 0x13D, 0x2A0 | 0x08009030 | D[3] | 0x20001470 u8 | on change post(1,0x11,0x10) | |
| CAN2 | 0x147, 0x2E1 | 0x0800849c (CAN2rx_2E1) | A=BE16(D[0],D[1]), B=BE16(D[2],D[3]); if A==old(0x20000034) and B==old(0x20000036): return | 0x20000034 u16, 0x20000036 u16 | otherwise post(1,0x10,0x1A), post(1,0x10,0x1B) | not listed |
| CAN2 | 0x147, 0x2E1 | 0x0800849c | D[0].b1 (A bit9) selects: set -> 0x20001460=A&0x1FF, 0x2000145E=0; clear -> 0x2000145E=A&0x1FF, 0x20001460=0; value 0x1FF -> 0 | 0x2000145e u16, 0x20001460 u16 | (above) | |
| CAN2 | 0x147, 0x2E1 | 0x0800849c | D[2].b1 (B bit9) selects: set -> 0x20001464=B&0x1FF, 0x20001462=0; clear -> 0x20001462=B&0x1FF, 0x20001464=0; value 0x1FF -> 0 | 0x20001462 u16, 0x20001464 u16 | (above) | |
| CAN2 | 0x180 | 0x08008ab8 (CAN2rx_180) | D[0] | 0x20001473 u8 | on change post(1,0x11,0x15) | not listed |
| CAN2 | 0x1F6 | 0x0800932c (CAN2rx_1F6) | any frame | 0x2000134d u8 := 1 (disables CAN1 0x2F8; FUN_0800312c clears it) | - | jl-c.dbc 0x1F6 "Constant" |
| CAN2 | 0x1F6 | 0x0800932c | (D[1]&0xF)<<1; 0xF -> 0 | 0x20001380 u8 | see the last 0x1F6 row | |
| CAN2 | 0x1F6 | 0x0800932c | (D[2]&0xF)<<1; 0xF -> 0 | 0x20001383 u8 | | |
| CAN2 | 0x1F6 | 0x0800932c | (D[3]&0xF)<<1; 0xF -> 0 | 0x20001384 u8 | | |
| CAN2 | 0x1F6 | 0x0800932c | (D[4]&0xF)<<1; 0xF -> 0 | 0x20001387 u8 | | |
| CAN2 | 0x1F6 | 0x0800932c | (D[5]&0xF)<<1; 0xF -> 0 | 0x20001381 u8 = 0x20001382 u8 | | |
| CAN2 | 0x1F6 | 0x0800932c | (D[6]&0xF)<<1; 0xF -> 0 | 0x20001385 u8 = 0x20001386 u8 | if 0x2000133f!=0: post(1,4,0), post(1,3,0) for each frame | |
| CAN2 | 0x1F9 | 0x080090ac (CAN2rx_1F9) | D[1] | 0x20001477 u8 | on change post(1,0x12,0x10) | sheet C 0x1F9 "4xe battery / Power" |
| CAN2 | 0x1F9 | 0x080090ac | D[3] | 0x20001476 u8 | on change post(1,0x12,0x10) | |
| CAN2 | 0x1F9 | 0x080090ac | D[7] | 0x20001475 u8 | on change post(1,0x12,0x10) | |
| CAN2 | 0x277 | 0x08008f6c (CAN2rx_277) | D[6]: 0x81 -> (1,1); 0x40 -> (0,1); 0x00 -> (0,0); other -> return, no update; tuple = (0x2000144e, 0x2000144f) | 0x2000144e u8, 0x2000144f u8 | each on change post(1,0x10,0x12) | jl-c.dbc 0x277 "TransferCase"; sheet C "4X4 STATUS AND AXLE DISCONNECT" |
| CAN2 | 0x27D, 0x30F | 0x080085d4 (CAN2rx_30F) | W0=BE16(D[0],D[1]); if W0!=0x1FF: (W0*4)/5 | 0x20001468 u16 | post(1,0x10,0x1B) for each frame with W0!=0x1FF (no check for change) | sheet IHS 0x30F "RADIO AMPLIFIER"; 0x27D not listed |
| CAN2 | 0x27D, 0x30F | 0x080085d4 | W1=BE16(D[2],D[3]); if !=0x1FF: (W1*4)/5 | 0x20001466 u16 | post(1,0x10,0x1A) | |
| CAN2 | 0x27D, 0x30F | 0x080085d4 | W2=BE16(D[4],D[5]); if !=0x1FF: (W2*4)/5 | 0x2000146c u16 | post(1,0x10,0x1C) | |
| CAN2 | 0x27D, 0x30F | 0x080085d4 | W3=BE16(D[6],D[7]); if !=0x1FF: (W3*4)/5 | 0x2000146a u16 | post(1,0x10,0x1C) | |
| CAN2 | 0x33A | 0x08009110 (CAN2rx_33A) | any frame | 0x2000134d u8 := 1 | - | jl-ihs.dbc 0x33A "Cabin_Temp"; sheet IHS "Cabin Temperature" |
| CAN2 | 0x33A | 0x08009110 | D[1]&0xF; 0xF -> 0 | 0x20001380 u8 | see the last 0x33A row | |
| CAN2 | 0x33A | 0x08009110 | D[2]&0xF; 0xF -> 0 | 0x20001383 u8 | | |
| CAN2 | 0x33A | 0x08009110 | D[3]&0xF; 0xF -> 0 | 0x20001384 u8 | | |
| CAN2 | 0x33A | 0x08009110 | D[4]&0xF; 0xF -> 0 | 0x20001387 u8 | | |
| CAN2 | 0x33A | 0x08009110 | D[5]&0xF -> 0x20001381 and 0x20001382; 0xF -> 0x20001381=0x20001380, 0x20001382=0x20001383 | 0x20001381 u8, 0x20001382 u8 | | |
| CAN2 | 0x33A | 0x08009110 | D[6]&0xF -> 0x20001385 and 0x20001386; 0xF -> 0x20001385=0x20001384, 0x20001386=0x20001387 | 0x20001385 u8, 0x20001386 u8 | if 0x2000133f!=0: post(1,4,0), post(1,3,0) for each frame | |

## Cross-handler state
| RAM | Written by | Effect in RX handlers |
|---|---|---|
| 0x2000134b | CAN1 0x34E (:=1 when (D[5]&0xF)==7); FUN_0800312c (:=0; boot only: FUN_0800650c -> FUN_080053cc -> FUN_0800312c, index.tsv; no literal pointer to it in the image) | !=0: the CAN1 0x34E handler ignores the frame; CAN1 0x30E skips D[0].b2/D[2].b6/D[0].b6; the q1 cmd 2 consumer changes FUN_0800ae9c -> FUN_0800b114 |
| 0x2000134d | CAN2 0x33A, CAN2 0x1F6 (:=1); FUN_0800312c (:=0) | !=0: the CAN1 0x2F8 handler ignores the frame |
| 0x2000133f | CAN1 0x332 ((D[1]&0x7F)==0x52) | is the condition for post(1,4,0)/post(1,3,0) in 0x2F8, 0x33A, 0x1F6 |
| 0x20001380-0x20001387 | CAN1 0x2F8, CAN2 0x33A, CAN2 0x1F6 | the same 8 bytes; 0x1F6 doubles the nibble (<<1), 0x33A/0x2F8 do not |
| 0x20001452, 0x20001454 | CAN2 0x025 and 0x108 (same handler) | the last received frame of either ID sets the value |
| 0x20000038/0x20001450/0x20001451 (0x340) and 0x20001452 (0x025/0x108) | both post (1,0x10,0x16) | FUN_0800ba68 case 0x16 reads 0x20001450\|0x20001451<<4 |
