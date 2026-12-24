# CAN MCU -> head-unit MCU: outbound UART packets, event queues, scheduler [firmware 603G20240818, simplecanupdate_dec_minus1.bin, static analysis]

Sources: Ghidra 12.2 decompile (fn/*.c), radare2 disassembly, and python reads of the binary. The radare2 disassembly verified each payload byte layout below that has the mark "disasm". The RAM init image came from an emulation of the scatter-load decompressor at 0x0800118c on 0x0800c3e4 -> 0x20000000 (0x7e4 bytes). All addresses are absolute. `g_state` = 0x2000133c (label from scripts/CanPre.java). Runtime-verified at the SoC side (49093 inbound frames, ../../../../captures/aucar_runtime/field_20261210_can_protocol/SUMMARY.md "Inbound frame counts"): the 2E frame, the CS, the LEN, CMD 0x30, and CMD 0x17. Other data is not runtime-verified.

## 1. Clock, USART1, IWDG

| Item | Value | Evidence |
|---|---|---|
| Clock tree (HSE, PLL, SYSCLK, APB1/APB2, crystal) | can_tx_hw.md §7 | |
| USART1 init | USART_Init(USART1, {baud 0x9600=38400, WordLength 0 (8 bit), StopBits 0 (1), Parity 0 (none), Mode 0x0C (TX+RX), HWFlow 0}) | FUN_08006084 @0x08006084, FUN_08005f98 @0x08005f98 |
| Frame format | 8N1, no flow control | same |
| BRR | PCLK2 72 MHz: int div = 72e6*25/(4*38400) = 11718 -> mantissa 117, fraction ((18*16+50)/100)=3 -> BRR 0x0753 -> 38400.0 baud exact | FUN_08005f98 formula (SPL) |
| USART1 interrupts | ITConfig 0x0626 (TCIE) and 0x0525 (RXNEIE); UE is set | FUN_08005f4c @0x08005f4c, FUN_08005f1a @0x08005f1a |
| Pins | PA9 (TX) mode byte 0x1C, speed 3 (SPL encoding 0x1C = GPIO_Mode_AF_OD, alternate-function open-drain); PA10 (RX) mode 0x04 (input floating); RCC APB2 enable 0x5 (GPIOA, AFIO) and 0x4000 (USART1) | FUN_08006084 |
| Re-init | FUN_080068f0(1) re-initialises USART1 at 38400 when the MCU wakes from sleep; FUN_080068f0(0) disables USART1 when the MCU enters sleep | FUN_080068f0 @0x080068f0 |
| IWDG | KR 0x5555, PR 5 (/128), RLR 0x270 (624), KR 0xAAAA, KR 0xCCCC | FUN_0800454c @0x0800454c (called from FUN_08005048 with 0x270) |
| IWDG timeout | 624*128/f_LSI; at the nominal LSI of 40 kHz, the timeout is 2.0 s; the actual LSI frequency is UNKNOWN | |
| IWDG feed (KR=0xAAAA) | FUN_080044e8 @0x080044e8: the main loop FUN_080052c8 calls it one time for each slot iteration; the long loops FUN_08003898, FUN_0800451c, FUN_08005a24, FUN_0800694c, FUN_08003584 also call it; the sleep wait loop FUN_080054dc has an inline feed | the callers are in index.tsv |
| Intentional reset by IWDG | FUN_0800b6fa (infinite loop after it sends E1 when arg>>8 == 0x0a); FUN_0800b7f0 (key arg 0x4102 x50: flash write, then infinite loop); FUN_08005d58 (SysTick reload overflow: infinite loop) | decompile |

## 2. TX path

| Item | Value | Function |
|---|---|---|
| Packet builder | static buffer 0x200010e8: [0]=0x2E, [1]=CMD, [2]=LEN, [3..]=payload, [LEN+3]=CS; CS = ~(CMD+LEN+sum(payload)) & 0xFF | uart_send_packet @0x08009da0 |
| TX ring | 250 bytes @0x20000f23; count u8 @0x20000f20, write idx u8 @0x20000f21, read idx u8 @0x20000f22 (wrap at 0xFA) | FUN_0800632c @0x0800632c |
| Ring full | free = 250 - count; if free < packet length -> return 3, and the function drops the packet (no retry) | FUN_0800632c, FUN_08006acc @0x08006acc |
| TX start | if the ring was empty before the enqueue: the function writes the first byte directly to USART1->DR and clears SR.TC | FUN_0800632c, FUN_08006ab8 @0x08006ab8 |
| TX continue | TC interrupt: the ISR moves the next byte from the ring to DR; ring empty -> read idx = write idx; the ISR clears SR.TC | USART1_rx_tx_isr @0x08006124 |
| Other users of TX ring | FUN_080052c8 enqueues raw ASCII "OSTaskRunning\n" (14 bytes, no 0x2E framing) one time at scheduler start | FUN_080052c8 @0x080052c8 |
| Re-entrancy | uart_send_packet uses one static buffer; all callers run in the main-loop task context (Q1 consumer) | |

## 3. RX path (for completeness of the 8-slot buffer)

The RX ISR, the 8-slot buffer, the checksum check, the consumer task, and the dispatch table are in uart_in_cmds.md §1 and §2.

## 4. Event queues

| Item | Value | Function |
|---|---|---|
| Queue array | 3 queues @0x200007e4 + q*0xA2: q0 0x200007e4, q1 0x20000886, q2 0x20000928 | FUN_08005128 @0x08005128 (init of all 3) |
| Queue header | byte0 = write idx | 0x80 full flag; byte1 = read idx | 0x80 empty flag; init {0x00, 0x80} | FUN_08005068 @0x08005068 |
| Entry | 40 x 4 bytes @+2: [0]=event cmd u8, [1]=do-not-care (r3 bits 8..15 of caller), [2..3]=arg u16 LE | FUN_08005140 |
| Post, de-duplicated | FUN_08005140(q, cmd, arg) @0x08005140: the function discards the event if an unread entry with the same cmd and arg exists, or if the queue is full | decompile |
| Post, no de-dup | FUN_08005238(q, cmd, arg) @0x08005238: the function discards the event only if the queue is full | decompile |
| Get | FUN_08005090(q) @0x08005090: copies the entry to 0x20000028; empty -> returned cmd byte = 0 | decompile |
| Queue 2 | no post site found (all 299 post call sites use q=0 or q=1) | disasm scan of all `bl 0x8005140` / `bl 0x8005238` |

### 4.1 Consumers

| Queue | Consumer task | Period | Events per run | Gate | Table |
|---|---|---|---|---|---|
| 0 (vehicle CAN TX) | FUN_080026c0 @0x080026c0 | 15 ms | 1 | CAN state u8 @0x20000030 == 3 (FUN_08002fd8) and u32 @0x20001358 < 5001 (ms since g_state became 0, FUN_080030d0) and 1 <= cmd <= 0x19 | 0x0800c35c, 26 x u32, called with arg u16 |
| 1 (UART TX to head unit) | FUN_08003950 @0x08003950 | 35 ms | 1 | cmd < 0x15 | 0x0800c0a8, 21 x u32, called with arg u16 |

The maximum outbound packet rate from queue 1 is 1 packet per 35 ms (except chained packets that post more events; each chained packet also takes one 35 ms slot).

### 4.2 Queue 1 table 0x0800c0a8 (UART TX)

| Idx (event cmd) | Table addr | Target | UART CMD | LEN |
|---|---|---|---|---|
| 0x00 | 0x0800c0a8 | FUN_0800ba62 (bx lr) | none (empty-queue result) | - |
| 0x01 | 0x0800c0ac | FUN_0800b7f0 | 0x20 (conditional) | 2 |
| 0x02 | 0x0800c0b0 | FUN_0800ae7c -> FUN_0800ae9c (u8 @0x2000134b == 0) / FUN_0800b114 (else) | 0x21 | 8 |
| 0x03 | 0x0800c0b4 | FUN_0800bed4 | 0x22 | 4 |
| 0x04 | 0x0800c0b8 | FUN_0800b720 | 0x23 | 4 |
| 0x05 | 0x0800c0bc | FUN_0800b508 | 0x24 | 2 |
| 0x06 | 0x0800c0c0 | FUN_0800b4b4 | 0x29 | 2 |
| 0x07 | 0x0800c0c4 | FUN_0800bf14 | 0x28 | 4 |
| 0x08 | 0x0800c0c8 | FUN_0800b5d8 | 0x14 | 1 |
| 0x09 | 0x0800c0cc | FUN_0800b414 | 0x17 | 8 |
| 0x0A | 0x0800c0d0 | FUN_0800b410 (bx lr) | none | - |
| 0x0B | 0x0800c0d4 | FUN_0800b5f8 | 0x40 | 4 |
| 0x0C | 0x0800c0d8 | FUN_0800bed0 (bx lr) | none | - |
| 0x0D | 0x0800c0dc | FUN_0800bdb8 | 0x60 | 4 |
| 0x0E | 0x0800c0e0 | FUN_0800ba60 (bx lr) | none | - |
| 0x0F | 0x0800c0e4 | FUN_0800b6f8 (bx lr) | none | - |
| 0x10 | 0x0800c0e8 | FUN_0800ba68 | 0x11 | 4 |
| 0x11 | 0x0800c0ec | FUN_0800bcf0 | 0x12 | 2 |
| 0x12 | 0x0800c0f0 | FUN_0800b760 | 0x13 | 7 |
| 0x13 | 0x0800c0f4 | FUN_0800bf50 | 0x30 | 16 |
| 0x14 | 0x0800c0f8 | FUN_0800b6fa | 0xE1 | 1 |

Each target address occurs exactly one time in the binary as a literal (only in this table). Only 0x08003970 (FUN_08003950) refers to the table. uart_send_packet has no other callers.

### 4.3 Queue 0 table 0x0800c35c (vehicle CAN TX; no UART output)

| Idx | Target | Callees |
|---|---|---|
| 0x00 | 0x08007c3c | (stub, 4 B) |
| 0x01 | 0x08007c40 | CAN_Transmit |
| 0x02 | 0x08006e84 | CAN_Transmit |
| 0x03 | 0x08007bd0 | CAN_Transmit |
| 0x04 | 0x08006e9c | CAN_Transmit |
| 0x05 | 0x08006f64 | CAN_Transmit |
| 0x06 | 0x08006bec | FUN_08006c14 / FUN_08006c80, then FUN_08005140(1,2,1) -> UART 0x21 |
| 0x07 | 0x08006d80 | FUN_08006da0 / FUN_08006dec |
| 0x08 | 0x08006e38 | CAN_Transmit |
| 0x09 | 0x08006ff8 | CAN_Transmit |
| 0x0A | 0x08007010 | CAN_Transmit |
| 0x0B | 0x08007ad4 | CAN_Transmit |
| 0x0C | 0x08007b14 | CAN_Transmit |
| 0x0D | 0x08007038 | CAN_Transmit, FUN_08005238(0,0x12..0x17,1..4) |
| 0x0E | 0x08007314 | (stub, 2 B) |
| 0x0F | 0x08006fb4 | CAN_Transmit |
| 0x10 | 0x08007be8 | CAN_Transmit |
| 0x11 | 0x08007b68 | CAN_Transmit |
| 0x12 | 0x08007884 | CAN_Transmit |
| 0x13 | 0x08007318 | CAN_Transmit |
| 0x14 | 0x080076e4 | CAN_Transmit |
| 0x15 | 0x080079ac | CAN_Transmit |
| 0x16 | 0x08007494 | CAN_Transmit |
| 0x17 | 0x080075bc | CAN_Transmit |
| 0x18 | 0x08006b58 | CAN_Transmit (StdId 0x3A0) |
| 0x19 | 0x08006ae0 | CAN_Transmit |

Periodic source of queue 0: FUN_08002708 @0x08002708 (1 ms task): table @0x2000147c, entries 1..0x19 of {u16 countdown, u16 reload}; on countdown 1->0: reload, FUN_08005238(0, idx). Other q0 posters: FUN_080016fc, FUN_08001b0c, FUN_08001f18, FUN_08003014, CAN1rx_401, CAN1rx_43E, UARTcmd_85, UARTcmd_C6, FUN_08007038, FUN_0800b7f0.

## 5. Outbound packet payloads and triggers

The meanings of the RAM variables (vehicle signal names, units) are UNKNOWN. The CAN field extraction is in rx_handlers.md. Notation: `u8 @A` = byte at RAM address A; `u16 @A` = little-endian halfword (ldrh). "Writers" = functions whose decompile assigns the variable (regex over fn/*.c). The list can be missing indexed writes through g_state+offset.

### 5.1 CMD 0x11 (LEN 4) - FUN_0800ba68 @0x0800ba68, event (1,0x10,sub)

Byte0 = sub. A sub that is not in the table gives no packet. The disassembly verified the ldrb/ldrh widths (disasm-verified).

| sub | b1 | b2 | b3 | Writers of sources | Posted by (site) |
|---|---|---|---|---|---|
| 0x10 | u8 @0x2000144a | u8 @0x2000144b | 0 | CAN1rx_252 | CAN1rx_252 (0x08008346); after the send, posts (1,0x10,0x11) |
| 0x11 | u8 @0x2000144c | 0 | 0 | CAN1rx_371 | CAN1rx_371 (0x0800965a); chain from sub 0x10 (0x0800baac) |
| 0x12 | u8 @0x2000144d | u8 @0x2000144e | u8 @0x2000144f | CAN1rx_332; CAN2rx_277 | CAN1rx_332 (0x08008bfc), CAN2rx_277 (0x08008fae, 0x08008fc8) |
| 0x16 | (u8 @0x20001450) \| (u8 @0x20001451 << 4) | hi(S) | lo(S) | CAN1rx_340; CAN2rx_108 (0x20001452/54) | CAN1rx_340 (0x080087f2), CAN2rx_108 (0x0800980e) |
| 0x17 | hi(U) | lo(U) | 0 | CAN2rx_108 | CAN2rx_108 (0x080097ea) |
| 0x18 | hi(u16 @0x20001456) | lo | 0 | CAN1rx_24E | CAN1rx_24E (0x08007d52) |
| 0x19 | hi(u16 @0x20001458) | lo | 0 | CAN1rx_24E | CAN1rx_24E (0x08007d2a) |
| 0x1a | hi(R1) | lo(R1) | u8 @0x20001466 | CAN2rx_2E1; CAN2rx_30F | CAN2rx_2E1 (0x080084b8, 0x080084e0), CAN2rx_30F (0x08008640) |
| 0x1b | hi(R2) | lo(R2) | u8 @0x20001468 | CAN2rx_2E1; CAN2rx_30F | CAN2rx_2E1 (0x080084c2, 0x080084ea), CAN2rx_30F (0x0800860a) |
| 0x1c | lo(u16 @0x2000146a) | lo(u16 @0x2000146c) | 0 | CAN2rx_30F | CAN2rx_30F (0x08008676, 0x080086ac) |

| Term | Formula (integer, from decompile + disasm) |
|---|---|
| S | a = u16 @0x20001454; if a < 2000: S = 0 else S = ((a-2000)>>3)/9 + (u16 @0x20001452 > 0x200 ? ((u16 @0x20001452 - 0x200)>>2)/27 : 0) |
| U | a = u16 @0x20001454; a < 2000 ? 0 : ((a-2000) & 0x3FFFF)>>2 |
| R1 | v = u16 @0x2000145e, w = u16 @0x20001460: v != 0 ? 0x22E - ((v-1) - v/5) : (w != 0 ? 0x96 - ((w-1) - w/5) : 0x96) |
| R2 | v = u16 @0x20001464, w = u16 @0x20001462: same formula as R1 |

### 5.2 CMD 0x12 (LEN 2) - FUN_0800bcf0 @0x0800bcf0, event (1,0x11,sub)

| sub | b1 | Writer | Posted by | Chain after send |
|---|---|---|---|---|
| 0x10 | u8 @0x2000146e | CAN1rx_30A | CAN1rx_232 (0x0800836e), CAN1rx_30A (0x0800887c), CAN2rx_2A0 (0x0800904e, 0x0800906c), CAN1rx_2C2 (0x0800996a) | posts (1,0x11,0x11) (0x0800bd22) |
| 0x11 | u8 @0x2000146f | CAN1rx_232 | chain | posts (1,0x11,0x12) |
| 0x12 | u8 @0x20001470 | CAN2rx_2A0 | chain | posts (1,0x11,0x13) |
| 0x13 | u8 @0x20001471 | CAN1rx_2C2 | chain | posts (1,0x11,0x14) |
| 0x14 | u8 @0x20001472 | CAN2rx_2A0 | chain | none |
| 0x15 | u8 @0x20001473 | CAN2rx_180 | CAN2rx_180 (0x08008ad6) | none |

Each (1,0x11,0x10) event causes 5 packets, sub 0x10..0x14, with a spacing of >= 35 ms.

### 5.3 CMD 0x13 (LEN 7) - FUN_0800b760 @0x0800b760, event (1,0x12,sub) [disasm]

| sub | b0 | b1 | b2 | b3 | b4 | b5 | b6 | Posted by |
|---|---|---|---|---|---|---|---|---|
| 0x10 | 0x10 | u8 @0x20001474 (CAN1rx_398) | 0 | 0 | 0 | 0 | 0 | CAN1rx_398 (0x08008970), CAN2rx_1F9 (0x080090ca, 0x080090e8, 0x08009106); after the send, posts (1,0x12,0x11) |
| 0x11 | 0x11 | 0 (u8 @0x20001475 >> 8; always 0) | u8 @0x20001475 | u8 @0x20001476 | u8 @0x20001477 | u8 @0x20001478 | u8 @0x20001479 | chain from 0x10; FUN_08005408 (0x080054d0) when the computed value u8 @0x20001479 changes |

Writers: 0x20001475/76/77 CAN2rx_1F9; 0x20001478 CAN1rx_332; 0x20001479 FUN_08005408 @0x08005408 (task FUN_080063d8 evaluates it every 300 ms):

| Condition (A = u8 @0x20001475, B = u8 @0x20001477, C = u16 @0x20001352) | u8 @0x20001479 |
|---|---|
| A == 0 and B == 0x7D | 0 |
| A == 0, B > 0x7D, C > 1 | 1 |
| A == 0, B < 0x7D, C > 1 | 2 |
| A != 0, B > 0x7D, C >= 2 | 3 |
| A != 0, B <= 0x7C | 4 |
| A == 0, B > 0x7D (C <= 1) | 5 |
| A != 0, B > 0x7D (C < 2) | 6 |
| otherwise | 0 |

### 5.4 CMD 0x14 (LEN 1) - FUN_0800b5d8 @0x0800b5d8, event (1,8,*)

| Byte | Source | Writer | Posted by |
|---|---|---|---|
| b0 | u8 @0x20001343 | CAN1rx_2FA | CAN1rx_2FA (0x080089e2) (1,8,0) |

### 5.5 CMD 0x17 (LEN 8) - FUN_0800b414 @0x0800b414, event (1,9,*)

| Byte | Source |
|---|---|
| b0..b6 | u8 @0x200013cc, 0x200013cd, 0x200013ce, 0x200013cf, 0x200013d0, 0x200013d1, 0x200013d2 |
| b7 | (u8 @0x200013d3 != 0 ? 0x80 : 0) \| (u8 @0x200013d4 != 0 ? 0x40 : 0) \| u8 @0x200013d5 |

Writers: FUN_0800312c (defaults), UARTcmd_84 @0x08009e58 (inbound 0x84: payload[0] = item 1..7 -> 0x200013cc..d2; 8 -> defaults {1,0x14,10,10,10,10,10, d3=1, d4=1, d5=0}; 9 -> 0x200013d5; 10 -> 0x200013d4; value = payload[1]). Posted by: UARTcmd_84 (0x08009f52) (1,9,1) after each inbound 0x84.

### 5.6 CMD 0x20 (LEN 2) - FUN_0800b7f0 @0x0800b7f0, event (1,1,arg), arg = (code << 8) | state

| Condition on code (arg>>8) | Action |
|---|---|
| (code & 0xC0) == 0x00 | CMD 0x20 [code, state] |
| code == 0xEA and u8 @0x2000003f >= 3; code == 0xEB and u8 @0x20000040 >= 3 | CMD 0x20 [0x1B, state] |
| code == 0xEA/0xEB, counter < 3 | no UART; FUN_080016c8(0x9000 + state) |
| (code & 0xC0) == 0x80, state == 0 | no UART 0x20; FUN_080016c8(code<<8) (code 0x99 cycles 0x89,0x8A,0x8B,0x88) |
| (code & 0xC0) == 0x40, state == 0 | no UART; sets the CAN TX RAM (0x2000155a/56/54/67/57) and FUN_08005140(0,7) or (0,8) |
| arg == 0x4302 | re-registers task 0x08003200 (4000 ms one-shot) |
| arg == 0x4102 received 50 times in sequence (u8 @0x2000002f) | toggles u8 @0x2000134a, writes flash 0x0801F804, infinite loop (IWDG reset) |

state: 1 = press (FUN_08004750), 0 = release (FUN_0800672c), 2 = repeat (FUN_0800672c: first when hold counter u16 @0x20001300+i*10 >= 1201 ms, then every 100 ms; the 30 ms task FUN_080047e8 evaluates it). FUN_080016c8 @0x080016c8 also posts (1,0x13,1) (-> CMD 0x30). When u8 @0x2000134b != 0, FUN_080016c8 also posts (1,2,0) (-> CMD 0x21).

Key sources that post (1,1,arg) through FUN_08005238 (no de-dup):

| Source | Slot | Codes | Function |
|---|---|---|---|
| CAN1rx_22D @0x08009664 | 5 | decode: rx_handlers.md "0x22D decode" | FUN_08004750 on change |
| CAN1rx_318 @0x08009710 | 5 | decode: rx_handlers.md "0x318 decode" | FUN_08004750 on change |
| ADC ladder, FUN_080067f0 @0x080067f0 from task FUN_080047e8 | 2 | ADC u16 @0x200012f8, v = (adc & 0xFFF)>>4; table @0x20000059 (RAM init) {min,max,code}: {0,10,0xEA} {29,49,0x42} {62,82,0x43} {101,121,0xEB} {134,154,0x8C} {171,191,0x46} {201,221,0x41}; debounce 2 equal samples | FUN_08004750 |
| ADC channels 3, 4 | 3, 4 | table length 0 -> disabled | FUN_080067f0 |
| FUN_08004a20 @0x08004a20 (every 22nd run of 3 ms task FUN_08004d48) | - | flags u8 @0x2000003b..0x2000003e; posts press+release pairs: 0x01/0x02 (counter >= 4 default), 0x03/0x04 (counter 3), 0x19/0x1A (counter 5 and u8 @0x200013d6 == 1) else 0x03/0x04; counter 0..2 -> FUN_080016c8(0x84xx/0x85xx/0x94xx/0x95xx/0x86xx/0x87xx) (no UART 0x20) | FUN_08005238(1,1,...) |

### 5.7 CMD 0x21 (LEN 8) - event (1,2,*), selector FUN_0800ae7c @0x0800ae7c on u8 @0x2000134b

Variant A: u8 @0x2000134b == 0 -> FUN_0800ae9c @0x0800ae9c [disasm]. ON = (u8 @0x2000136a != 0); ON is stored to u8 @0x20001364.

| Byte | ON | OFF |
|---|---|---|
| b0 | 0x80 \| (u8 @0x20001366 or u8 @0x20001365 ? 0x40) \| (u8 @0x20001367 ? 0x20) \| (u8 @0x20001366 ? 0x08) \| (u8 @0x20001368 == 0 ? 0x04) | 0 |
| b1 | (u8 @0x20001371 ? 0x80) \| (u8 @0x20001372 ? 0x40) \| (u8 @0x20001373 ? 0x20) \| (u8 @0x20001366 ? 0x0F : u8 @0x2000136a) | 0 |
| b2 | T(u8 @0x2000136c) | 0 |
| b3 | u8 @0x20001346 != 0 ? T(u8 @0x2000136c) : T(u8 @0x2000136e) | 0 |
| b4 | (u8 @0x20001376 == 4 ? 0x80, also stored to 0x20001374) \| (u8 @0x20001369 ? 0x40) \| (u8 @0x20001375 ? 0x08) \| (u8 @0x20001398 == 0 ? 0x01) | 0 |
| b5 | ((u8 @0x2000137b & 0x0F) << 4) \| u8 @0x2000137c | same |
| b6 | 0 | 0 |
| b7 | ((u8 @0x2000137d & 0x0F) << 4) \| u8 @0x2000137e \| (u8 @0x2000137f ? 0x80) | same |

Variant B: u8 @0x2000134b != 0 -> FUN_0800b114 @0x0800b114 [decompile]. ON = (u8 @0x2000136b != 0).

| Byte | ON | OFF |
|---|---|---|
| b0 | 0x80 \| (u8 @0x20001365 ? 0x40) \| (u8 @0x20001367 ? 0x20) | u8 @0x20001367 ? 0x20 : 0 |
| b1 | M \| u8 @0x2000136b, M from u8 @0x20001377: 0->0x40, 1->0x60, 2->0x20, 3->0xA0, 4->0x80, other->0x40 (also written to 0x20001371..73) | 0 |
| b2, b3 | u8 @0x20001375 != 0 ? T(0) (=0) : T(u8 @0x2000136d) | 0 |
| b4 | (u8 @0x20001377 == 4 ? 0x80) \| (u8 @0x20001369 ? 0x40) \| (u8 @0x20001375 ? 0x08) \| (u8 @0x20001398 == 0 ? 0x01) | u8 @0x20001369 ? 0x40 : 0 |
| b5, b6, b7 | same as variant A | same as variant A |

T(x) = FUN_0800bf98 @0x0800bf98: u8 @0x20001398 == 0 -> FUN_0800c004, else FUN_0800bfb8.

| Function | u8 @0x2000134b == 0 | u8 @0x2000134b != 0 |
|---|---|---|
| FUN_0800c004 @0x0800c004 | 0x7E->0xFF; 0->0; 1..0x30 -> x+0x2C; 0x31..0x7D -> x; >=0x7F -> 0 | 0x11->0xFF; 0->0; else (2x+0x3A)&0xFF |
| FUN_0800bfb8 @0x0800bfb8 | 0x7E->0xFF; 0->0; 1..0x30 -> x+0x12; 0x31..0x7D -> x; >=0x7F -> 0 | 0x11->0xFF; 0->0; else (2x+0x1E)&0xFF |

Writers: 0x20001365-68 CAN1rx_30E; 0x20001369 CAN1rx_30E, FUN_08003d88, FUN_08003f9c; 0x2000136a/6c/6e/76 CAN1rx_34E (+FUN_0800312c); 0x2000136b/6d FUN_08001b0c, FUN_0800312c; 0x20001375 CAN1rx_30E, FUN_08001b0c; 0x20001377 FUN_0800312c; 0x2000137b-7f CAN1rx_31E; 0x20001346 CAN1rx_34E; 0x2000134b CAN1rx_34E, FUN_0800312c; 0x20001394..98 FUN_0800312c and UARTcmd_C6 sub-handlers 0x0800a0fa..0x0800a222 (toggle +0x58..+0x5c of g_state).

Posted by: (1,2,0): CAN1rx_30E (6 sites 0x08007eea..0x08007fba), CAN1rx_34E (5 sites 0x0800800e..0x0800812a), CAN1rx_31E (5 sites 0x080083ae..0x08008490), FUN_080016c8 (0x080016de, variant B only), FUN_0800b5f8 sub 0x01 (0x0800b664). (1,2,1): FUN_08006bec (q0 idx 6, 0x08006c0a), UARTcmd_C6 (0x0800a128, 0x0800a16a, 0x0800a1aa, 0x0800a1ea, 0x0800a21e).

### 5.8 CMD 0x22 / 0x23 (LEN 4)

| CMD | Function | Payload | Event | Posted by |
|---|---|---|---|---|
| 0x22 | FUN_0800bed4 @0x0800bed4 | u8 @0x20001384, 0x20001385, 0x20001386, 0x20001387 | (1,3,0) | CAN1rx_2F8 (0x08009212), CAN2rx_1F6 (0x0800931e), CAN2rx_33A (0x0800941c) |
| 0x23 | FUN_0800b720 @0x0800b720 | u8 @0x20001380, 0x20001381, 0x20001382, 0x20001383 | (1,4,0) | CAN1rx_2F8 (0x08009208), CAN2rx_1F6 (0x08009314), CAN2rx_33A (0x08009412) |

Writers of 0x20001380..87: CAN1rx_2F8, CAN2rx_1F6, CAN2rx_33A. Post order in each handler: (1,4,0) then (1,3,0) -> the MCU sends 0x23 before 0x22.

### 5.9 CMD 0x24 (LEN 2) - FUN_0800b508 @0x0800b508, event (1,5,*)

| Byte | Bits |
|---|---|
| b0 | 0x80 u8 @0x2000138d; 0x40 u8 @0x2000138c; 0x20 u8 @0x2000138f; 0x10 u8 @0x2000138e; 0x08 u8 @0x20001390; 0x01 always |
| b1 | 0x08 g_state u8 @0x2000133c; 0x04 u8 @0x20001341; 0x02 u8 @0x20001342; 0x01 u8 @0x2000133f |

Writers: 0x2000138c-90, 0x20001341 CAN1rx_2FA; 0x2000133c CAN1rx_122, FUN_0800312c, FUN_08003f9c; 0x2000133f CAN1rx_332; 0x20001342: no writer found. Posted by: CAN1rx_2FA (5 sites 0x08008a0a..0x08008aae) (1,5,0).

### 5.10 CMD 0x28 (LEN 4) - FUN_0800bf14 @0x0800bf14, event (1,7,*) [disasm]

| b0 | b1 | b2 | b3 |
|---|---|---|---|
| lo(u16 @0x20001352) | hi(u16 @0x20001352) | lo(u16 @0x20001350) | hi(u16 @0x20001350) |

Writer: CAN1rx_322. Posted by: CAN1rx_322 (0x080095da, 0x080095fc) (1,7,0).

### 5.11 CMD 0x29 (LEN 2) - FUN_0800b4b4 @0x0800b4b4, event (1,6,*) [disasm]

| Value | b0 | b1 |
|---|---|---|
| a = u16 @0x2000138a; V = a <= 0x1000 ? 0x1000 - a : 0xFFFF - (a - 0x1000) | lo(V) | hi(V) |

Writer: CAN1rx_252, FUN_0800312c. Posted by: periodic task FUN_080063d8 @0x080063d8 every 300 ms while u8 @0x2000133f != 0 (0x080063ec, (1,6,0)); CAN1rx_332 (0x08008afe, (1,6,0xD0)).

### 5.12 CMD 0x30 (LEN 16) - FUN_0800bf50 @0x0800bf50, event (1,0x13,*) [disasm]

| Bytes | Content |
|---|---|
| b0..b11 | ASCII "603G20240818" (memcpy 32 B from 0x0800c0fc) |
| b12 | 'M' (0x4D) if u8 @0x2000134b != 0; else 'S' (0x53) if u8 @0x20001346 != 0; else 'D' (0x44) |
| b13 | 0x09 |
| b14, b15 | 0x00, 0x00 |

Posted by (all (1,0x13,1)): FUN_08004d88 (0x08004dfa, one time at boot), UARTcmd_81 (0x0800ad1c), UARTcmd_90 -> UARTcmd_81, CAN1rx_34E (0x08007fec), FUN_080016c8 (0x080016f0; reached from UARTcmd_82, FUN_0800b7f0, FUN_08004a20).

### 5.13 CMD 0x40 (LEN 4) - FUN_0800b5f8 @0x0800b5f8, event (1,0x0B,sub)

b0 = sub; b1..b3 come from the helper; sub not in the table -> payload 00 00 00 00.

| sub | Helper | b1 | b2 | b3 | Posted by |
|---|---|---|---|---|---|
| 0x00 | FUN_08009a90 | u8 @0x20001393: 0->0x01, 1->0x02, 2->0x04, other->0x01 | 0 | 0 | CAN1rx_332 (0x08008b52) |
| 0x01 | FUN_08009c84 | 0x20001396: 0->0x04,1->0x06,2->0,3->0x02,else 0x04 \| 0x20001395: 1->0 else 0x08 \| 0x20001398: 1->0 else 0x10 \| 0x20001397: 0->0,1->0x20,else 0x40 \| 0x20001394: 1->0 else 0x80 \| 0x20001399: 1->0x01 | 0 | 0 | CAN1rx_332 (0x08008c24); UARTcmd_C6 (0x0800a11e, 0x0800a160, 0x0800a196, 0x0800a1dc, 0x0800a214); after the send, posts (1,0x0A,0) (stub) and (1,2,0) |
| 0x20 | FUN_08009ac8 | u8 @0x200013a0 | u8 @0x200013a1 \| (0x200013a3 ? 0x80) | 0x200013a2 \| 0x2000139f<<2 \| 0x200013b4<<3 \| 0x200013b5<<4 | CAN1rx_3DE (5 sites), CAN1rx_3B2 (0x08008ffe, 0x08009026) |
| 0x30 | FUN_08009b24 | 0x200013a4 \| a5<<1 \| a3<<2 \| a6<<3 \| a9<<5 \| ab<<7 (0x200013xx) | 0x200013a8 \| 0x200013aa<<2 | u8 @0x200013a7 | CAN1rx_3DE (6), CAN1rx_1C0 (0x080090a2), CAN1rx_34A (0x0800986e), CAN1rx_2F0 (0x0800999e) |
| 0x40 | FUN_08009bd0 | u8 @0x200013a0 | u8 @0x200013ae | u8 @0x200013ad | CAN1rx_3DE (0x08008d64, 0x08008ee8), CAN1rx_2F0 (0x080099c6) |
| 0x50 | FUN_08009c64 | 0x200013bf<<4 \| 0x200013c0 | 0 | 0 | CAN1rx_332 (0x08008ce4), CAN1rx_38F (0x0800983a) |
| 0x90 | FUN_08009a80 | u8 @0x200013ac | 0 | 0 | CAN1rx_31E (0x08008468) |
| 0xA0 | FUN_080099d0 [disasm] | 0x200013bc \| 0x2000139a<<1 \| 0x200013c1<<2 \| 0x200013c1<<3 \| 0x2000139d<<4 \| 0x2000139c<<6 | 0x200013bd \| 0x200013bd<<2 \| 0x2000139e<<7 | 0x200013b6<<2 | CAN1rx_30A, CAN1rx_332, CAN1rx_3DE (2), CAN1rx_2F2, CAN1rx_2D0, CAN1rx_32A |
| 0xA1 | FUN_08009a60 | 0x2000139b<<3 \| 0x20001392 | 0 | 0 | CAN1rx_32A (0x080098e2, 0x0800990a) |
| 0xD0 | FUN_08009bf0 | 0x200013af \| b1<<1 \| b2<<2 \| b3<<3 \| b0<<4 (0x200013bx) | 0 | 0x200013b7 \| 0x200013b8<<1 \| 0x200013b9<<2 | CAN1rx_340, CAN1rx_30A (2), CAN1rx_332 (3), CAN1rx_3DE (2) |
| 0xD1 | FUN_08009ba4 | 0x200013c9<<2 \| 0x200013c8 | u8 @0x200013ca | 0 | CAN1rx_24E (0x08007d02), CAN1rx_2FA (0x080089b2), UARTcmd_C6 (0x0800ac1c) |

Writers (decompile): 0x20001392/9a/9b CAN1rx_32A; 0x20001393/99/b0/b2/b3/bc/c0 CAN1rx_332; 0x2000139c CAN1rx_2D0; 0x2000139d/b1/b9 CAN1rx_30A; 0x2000139e CAN1rx_2F2; 0x2000139f-a8, ae, b6-b8, c1 CAN1rx_3DE; 0x200013a9/ad CAN1rx_2F0; 0x200013aa CAN1rx_1C0; 0x200013ab CAN1rx_34A; 0x200013ac CAN1rx_31E; 0x200013af CAN1rx_340; 0x200013b4/b5 CAN1rx_3B2; 0x200013bf CAN1rx_38F; 0x200013c8 CAN1rx_24E; 0x200013c9 CAN1rx_2FA; 0x200013ca FUN_0800312c, UARTcmd_C6; 0x200013bd: no writer found.

### 5.14 CMD 0x60 (LEN 4) - FUN_0800bdb8 @0x0800bdb8, event (1,0x0D,*)

| Byte | Content |
|---|---|
| b0 | u8 @0x200013ec |
| b1 | u8 @0x200013ed |
| b2 | (0x200013ef ? 0x80) \| (0x200013f0 ? 0x40) \| (0x200013ee ? 0x20) \| (0x200013f4 == 0 ? 0x10) \| (0x200013f5 == 0 ? 0x08) \| u8 @0x200013f3 |
| b3 | 0x200013f6 ? 0x01 \| 0x200013f7 ? 0x02 \| 0x200013f8 ? 0x04 \| 0x200013f9 ? 0x08 \| 0x200013fa ? 0x10 \| 0x200013fb ? 0x20 |

Trigger: none found. None of the 299 post call sites posts cmd 0x0D. The analysis found no writer of 0x200013ec..0x200013fb.

### 5.15 CMD 0xE1 (LEN 1) - FUN_0800b6fa @0x0800b6fa, event (1,0x14,arg)

b0 = arg & 0xFF. If arg >> 8 == 0x0A: after the enqueue, the function goes into an infinite loop (no IWDG feed -> reset). All posts come from FUN_08005a24 @0x08005a24 (inbound 0xE0 handler UARTcmd_E0 @0x0800ad44), through FUN_08005238 (no de-dup). The E1 b0 value for each inbound 0xE0 sub-command (payload[0], u8 @0x20001022) is in uart_in_cmds.md §4 "0xE0".

## 6. Inbound command -> outbound packet

| Inbound CMD | Handler | Outbound result |
|---|---|---|
| 0x81 | UARTcmd_81 @0x0800ad14 | (1,0x13,1) -> 0x30 |
| 0x90 | UARTcmd_90 @0x0800ad3c -> UARTcmd_81 | 0x30 |
| 0x82 | UARTcmd_82 @0x08009e18 -> FUN_080016c8(code<<8) | 0x30; plus 0x21 if u8 @0x2000134b != 0; vehicle CAN TX via q0 |
| 0x84 | UARTcmd_84 @0x08009e58 | (1,9,1) -> 0x17 |
| 0xC6 (the Ghidra decompile of UARTcmd_C6 is incomplete; the post sites 0x0800a11e..0x0800a21e are only in the disassembly) | UARTcmd_C6 @0x08009fc8 | (1,0x0B,1)+(1,2,1) -> 0x40 sub 01 + 0x21 for toggles of 0x20001394..98; (1,0x0B,0xD1) -> 0x40 sub D1 (0x0800ac1c); q0 events (0,9),(0,0x0A),(0,0x0C) |
| 0xE0 | UARTcmd_E0 @0x0800ad44 -> FUN_08005a24 | 0xE1 (5.15; uart_in_cmds.md §4 "0xE0") |
| 0x85 | UARTcmd_85 @0x08009f60 | q0 (0,0x19) only |
| 0xCB | UARTcmd_CB @0x0800ad24 -> FUN_08001f18 | q0 (0,0x0B) only |
| 0xC0, 0xC7, 0xC9 | 0x0800ad4c, 0x0800ae14, 0x0800ac60 | RAM only, no post |

## 7. Scheduler

| Item | Value | Function |
|---|---|---|
| Tick | SysTick reload = SystemCoreClock/1000 - 1 = 71999 -> 1 ms; SysTick priority 0xF0; CTRL = 7 | FUN_08005d58 @0x08005d58 (arg 1000), FUN_08004fa8 |
| SysTick ISR | FUN_0800533c @0x0800533c only (task timer update) | SysTick_Handler @0x08005de0 -> FUN_08005dc0 |
| Task table | 20 slots x 16 B @0x200009cc: +0 fn ptr, +4 u32 countdown, +8 u32 period, +0xC u8 run count | FUN_08004f50 @0x08004f50 (add), FUN_08004ff4 @0x08004ff4 (remove by fn), FUN_08004fb4 @0x08004fb4 (remove by slot) |
| Tick update | per slot with fn: if countdown < 2: run count++ (saturates at 2), countdown = period if period != 0; else countdown-- -> interval = period ms; first run after approximately delay ms (delay 0 -> next tick) | FUN_0800533c |
| Main loop | prints "OSTaskRunning\n"; forever: for slot 0..19: IWDG feed; if run count != 0 and fn: run count--, call fn; if period == 0 remove slot (one-shot). The scheduler is cooperative, with no preemption | FUN_080052c8 @0x080052c8 |
| PendSV / SVC | PendSV_Handler @0x08005404, SVC_Handler @0x080058fc: 2-byte stubs | index.tsv |
| Boot order | Reset_Handler -> FUN_08005de8 (RCC reset, SystemInit clock, VTOR = 0x08001000) -> scatter-load -> FUN_0800650c: FUN_080053cc (queues, tasks clear, peripheral init), FUN_08005048 (GPIO FUN_08003d88, USART1 38400, FUN_0800156c, IWDG 0x270), add task 0x08004d88 (0,0), SysTick 1 ms, main loop | FUN_0800650c @0x0800650c |

Registered tasks (delay, period in ms; period 0 = one-shot):

| Registered by | Task | Delay | Period | Function / UART relevance |
|---|---|---|---|---|
| FUN_08003d88 (init, wake) | 0x08003200 | 400 | 0 | 2-wire device defaults; adds 0x08003898 (101,0); removes 0x080034a8 |
| FUN_0800650c | 0x08004d88 | 0 | 0 | registers the 10 tasks below, posts (1,0x13,1) -> CMD 0x30 at boot |
| FUN_08004d88 | 0x080026c0 | 0 | 15 | queue 0 consumer (vehicle CAN TX) |
| FUN_08004d88 | 0x08002f54 | 0 | 3 | CAN controller start state machine (u8 @0x20000030 0..4); state 3: can_rx_dispatch (CAN RX ring -> CANxrx_* handlers -> event posts) |
| FUN_08004d88 | 0x08004d48 | 2000 | 3 | FUN_08004570/FUN_08004660 inputs; FUN_08004a20 every 22nd run (66 ms) -> (1,1,..) |
| FUN_08004d88 | 0x08003900 | 0 | 15 | UART RX frame dispatcher |
| FUN_08004d88 | 0x08003950 | 0 | 35 | queue 1 consumer (UART TX) |
| FUN_08004d88 | 0x080047e8 | 2000 | 30 | ADC key ladder, key release/repeat (FUN_0800672c), PC2 output, 0x2000003f/0x20000040 |
| FUN_08004d88 | 0x080041b8 | 2 | 100 | GPIO outputs PC5 (g_state), PB1 (0x2000133f), PC4 (0x20001341); PC1 edge toggles 0x2000134e |
| FUN_08004d88 | 0x080063d8 | 0 | 300 | FUN_08005408 (-> CMD 0x13 sub 0x11 on change); (1,6,0) -> CMD 0x29 while 0x2000133f != 0; lookup tables 0x0800c2ac/0x0800c304 -> 0x20000796.. |
| FUN_08004d88 | 0x08005dc8 | 0 | 1 | software timers: FUN_08002fe4, FUN_08004978 (key hold counters), FUN_08005624, FUN_08002708 (queue 0 periodic posts), FUN_080030d0 (counters 0x20001354/56/58) |
| FUN_08004d88 | 0x080054dc | 0 | 100 | sleep state machine: bus-idle u32 @0x20001354 >= 3000 (can_rx_dispatch resets it) and 0x2000134e == 0 for 5000 ms -> USART1/ADC off, wait loop (IWDG fed) until PA11 or PC1 low -> re-init USART1, queues, rings |
| FUN_08003200 | 0x08003898 | 101 | 0 | 2-wire bus write 0x5F0/2 words (dev 0xEA); adds 0x08003584 (200,5000), 0x080039c4 (2000,0) |
| FUN_08003898 | 0x08003584 | 200 | 5000 | 2-wire bus writes |
| FUN_08003898 | 0x080039c4 | 2000 | 0 | 2-wire bus writes (dev 0xDE); adds 0x08003974 (2000,0) |
| FUN_080039c4 | 0x08003974 | 2000 | 0 | 2-wire bus writes (dev 0xBA); adds 0x080034a8 (200,35) |
| FUN_08003974 | 0x080034a8 | 200 | 35 | 2-wire bus sequence, writes and one read (gated by 0x20001344); detail: can_tx_hw.md §9, row PB6, PB7 |
| CAN1rx_401 | 0x08003014 | 500 | 0 | q0 posts (0,2)/(0,3) |
| CAN1rx_122, FUN_0800b7f0 (arg 0x4302) | 0x08003200 | 4000 | 0 | as above (removed first, re-added) |

2-wire bus = bit-banged GPIO routine FUN_08004478 @0x08004478 (MSB-first bits, start/stop); it is not USART.

The firmware sends only one UART packet on a fixed timer: CMD 0x29 (300 ms while u8 @0x2000133f != 0). All other packets are event-driven (CAN RX handler state change, inbound UART command, key input, chain posts).
