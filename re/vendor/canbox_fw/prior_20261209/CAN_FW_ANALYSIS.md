# CAN firmware 603G20240818 — master spec [static: r2 + Ghidra 12.2 + Unicorn emulation; runtime-verified at the SoC side: the 2E frame, CS, LEN, the 0x30 version reply, the 0x17 reply (49093 inbound frames, ../../captures/aucar_runtime/field_20261210_can_protocol/SUMMARY.md "Inbound frame counts"); other items not runtime-verified]

Image: simplecanupdate_dec_minus1.bin (the forum copy simplecanupdate.bin, decoded with byte-1). The detail files (tables with function addresses) are:
| File | Content |
|---|---|
| ghidra/analysis/rx_handlers.md | Each received ID: byte/bit/mask/scaling -> RAM var -> event |
| ghidra/analysis/uart_out_events.md | The event queues, the scheduler, the payload layout and the triggers of each outbound UART CMD, the USART1 configuration |
| ghidra/analysis/uart_in_cmds.md | Each inbound UART CMD, the 0xC6 item table (item names from Android FragmentJeep*), the update protocol |
| ghidra/analysis/can_tx_hw.md | Each transmitted CAN frame, the clocks/bit timing, the filters, GPIO, sleep/wake, the evidence for the MCU identity |
| ghidra/analysis/web_can_sources.md | The public sources for each ID [WEB], the conflicts; the DBC copies are in ../../third_party/web_dbc/ |
| ../../docs/aaos/AAOS_INTEGRATION_RESEARCH.md | AAOS VHAL/CAN HAL/OBD2/off-road research [WEB] |
| ghidra/ (fn/, all.c, index.tsv, scripts/) | The full decompile output; you can reproduce it |

## Image / MCU
| Item | Value |
|---|---|
| Load | Application 0x08001000-0x0800CB80, full image; the bootloader 0x08000000-0x08000FFF is not in the file |
| Update staging | 0x08010000-0x0801FFFF (UART 0xE0 writes to it), ready flag 0x55AA @0x0801F800; car-type byte @0x0801F804 |
| Encoding | byte+1 on the wire and in the file; the image has no crypto/signature; the image must contain "18WG" at offset 0x2002 |
| MCU | STM32F105/107-class (connectivity line, PLL2, 2 KB pages, flash >= 128 KB). The board YD-603 has an STM32F105RBT6 (marking-read, ../../hardware/aucar_bench/README.md:114). This chip is the CAN-box MCU that runs this firmware: INFERENCE (basis: class match; board name YD-603 and version 603G) |
| Clock | HSE 25 MHz (configured value) -> SYSCLK 72 MHz, APB1 36 MHz, APB2 72 MHz; SysTick 1 ms |
| Scheduler | 20-slot cooperative task table; IWDG approximately 2.0 s (40 kHz LSI nominal) |

## CAN controllers
| Ctrl | Pins | BTR | Rate | RX IDs | TX |
|---|---|---|---|---|---|
| CAN1 0x40006400 | PA11 RX / PA12 TX | BRP 36, SJW1, BS1 5, BS2 2 (75 %) | 125 kbit/s | 34 (filter banks 0-8, 16-bit list, FIFO0) | All TX frames |
| CAN2 0x40006800 | PB12 RX / PB13 TX | BRP 9, the same segments | 500 kbit/s | 16 (banks 14-17) | None |
Settings: Normal mode, ABOM on, NART off (auto-retransmit), AWUM off. Runtime: the SoC receives UART 0x28 (3744 frames) and UART 0x11 sub 0x17 (11117 frames) (../../captures/aucar_runtime/field_20261210_carsettings_can/can_frames_all.txt). Only CAN1rx_322 posts UART 0x28. Only the CAN2 0x025/0x108 handler posts UART 0x11 sub 0x17. Thus CAN1 receives 0x322 and CAN2 receives 0x025 or 0x108. CAN1 = IHS and CAN2 = C: INFERENCE (basis: public sources put 0x322 on IHS and 0x025 on C [WEB]; bit rates 125k/500k). Public sources also put 2F2/371 on CAN-C and 22F/30F/33A on IHS, opposite to the controller split, and report a gateway re-broadcast [WEB].

## Received IDs (handler -> UART CMD); shared handlers serve both IDs of a pair
CAN1 (125k): 122 1C0 22D 232 24E 252 2C2 2D0 2F0 2F2 2F8 2FA 30A 30E 318 31E 322 32A 332 339* 340 34A 34E 371 37A 38F 398 3B2 3C9 3DE 401 412* 43E 7FF
CAN2 (500k): 025=108, 09D*=22F*, 102*, 13D=2A0, 147=2E1, 180, 1F6, 1F9, 277, 27D=30F, 33A   (* = stub, ignored; X=Y share one handler)
Outputs: 0x3C9 and 0x37A post events that have empty consumers (no UART output). The steering buttons 0x318/0x22D -> key codes 0x01-0x12, press/hold(>=0x4B1 ms, repeat 100 ms)/release -> UART 0x20.

## UART to head-unit MCU (USART1 PA9/PA10, 38400 8N1)
Frame: 2E CMD LEN PAYLOAD CS, CS = (CMD+LEN+sum)&0xFF ^ 0xFF; RX LEN 1..0x7E. The firmware discards a frame with a bad CS and gives no indication. There is no ACK. At boot, the firmware sends "OSTaskRunning\n" without a frame.
| Outbound CMD | Event | Trigger |
|---|---|---|
| 0x20 keys | 1 | The steering keys |
| 0x21 status/temperature | 2 | 0x30E/0x31E/0x34E + 0xC6 units |
| 0x22, 0x23 | 3, 4 | 0x2F8, 0x1F6, 0x33A |
| 0x24 | 5 | 0x2FA (payload bits also from 0x122, 0x332) |
| 0x29 | 6 | A timer of 300 ms while 0x2000133f is set; the 0x332 rising edge |
| 0x28 | 7 | 0x322 |
| 0x14 | 8 | 0x2FA |
| 0x17 | 9 | 0x84 replies |
| 0x40 | 0B | 0xC6 replies; CAN1 RX 0x332, 0x3DE, 0x30A, 0x2D0, 0x2F0, 0x2F2, 0x32A, 0x340, 0x24E, 0x2FA, 0x34A, 0x1C0, 0x31E, 0x38F, 0x3B2 |
| 0x60 | 0D | The firmware never posts this event |
| 0x11, 0x12, 0x13 | 10, 11, 12 | Chains of multiple sub-IDs from CAN data |
| 0x30 version | 13 | Boot, 0x81/0x90, 0x34E, keys: "603G20240818"+{M,S,D}+09 00 00 |
| 0xE1 | 14 | Update replies |
The firmware drains queue 1 every 35 ms, one packet in each run. The full byte layouts: uart_out_events.md.
| Inbound CMD | Function |
|---|---|
| 0x81, 0x90 | version query -> 0x30 |
| 0x82, 0xCB | keys -> CAN 0x342/0x302/0x273/0x2D3 (mode flag 0x2000134b from CAN 0x34E) |
| 0x84 | Amplifier (volume, fader, balance, bass, treble, mid, speed vol, surround, reset) -> periodic 0x30F |
| 0x85 | -> CAN 0x243 |
| 0xC0 | Audio source -> 0x317 + 0x328 text |
| 0xC6 | Vehicle settings: the firmware handles 56 item values -> CAN 0x314 [feature, op, value] x2 then [00 00 00] x2 (D5/EB -> 0x302; EC -> 0x3A0 index; units items 03/04/05/07/08 -> UART 0x40); 46 items that the Canbus app sends have no firmware handler, which includes 0xE3 (Remote Start, customerType 4/61) and 0x45; the firmware ignores these frames (ghidra/analysis/uart_in_cmds.md §5) |
| 0xC7 | Date/time -> 0x350 |
| 0xC9 | -> 0x35C (only when the 0x322 value is > 2) |
| 0xE0 | Firmware update (sub 1 start, 2 size+erase, 3 64-B blocks, 4 finish) -> 0xE1 |

## Transmitted CAN frames (CAN1 only; 15 ms TX task, gated: CAN running AND (ignition flag OR < 5 s after off))
| ID | Period / trigger |
|---|---|
| 0x12B | 100 ms |
| 0x30F, 0x273, 0x2D3, 0x2D4, 0x342, 0x302, 0x317(+4x 0x328), 0x35C, 0x3A0, 0x243 | 1000 ms |
| 0x350 | 1500 ms (date/time) |
| 0x314 | On 0xC6 settings |
| 0x43C, 0x43F | on RX 0x401 / 0x43E |
0x328: 4 frames after each 0x317; byte0 0x20/0x10/0x00 (count-down), byte1 0x41 then 0x01, bytes 2-7 UTF-16BE, 9-char field; the texts "AUDIO OFF","AM nnnn","FM nnn.nn","USB","AUX","BLUETOOTH" [static]; the line-code meanings (1 source, 2 artist, 3 title) [WEB].
0x3A0: byte4 0x20, byte7 = table[idx] (table @0x08006bd0, idx default 1, range 1..18 through 0xC6 EC); the meaning is UNKNOWN ([WEB] camera view).

## Power / wake (bench-relevant)
| Item | Value |
|---|---|
| Boot | Ignition flag = 1 -> periodic TX starts without 0x122 |
| Ignition | CAN1 0x122 byte0 != 0 -> flag 1; the PC5 output follows the flag |
| Sleep | >= 8.2 s without a filtered CAN1 frame -> CAN stop, outputs low, 500 kHz busy-poll |
| Wake | PA11 (CAN1 RX) low or PC1 low; the flag stays 0 until 0x122 byte0 != 0 |
| Hazard | Key 0x41 held approximately 6 s (50 events) -> erase 0x08010000-0x0801FFFF, rewrite car-type, watchdog reset |

## Path to Android
vehicle CAN -> this MCU -> USART1 38400 (2E frames) -> head-unit MCU (runtime firmware version string "RL9Ac_WYDa13____F033", ../../captures/aucar_runtime/field_20261211_probe_05/13_logcat_all.txt:33708, ../../captures/aucar_runtime/field_20261210_carsettings_can/logcat_buffer.txt:30595; silicon part UNKNOWN) -> /dev/ttyHS1 115200 -> EventCenter opcode dispatch -> broadcasts -> Canbus app. The SoC-side framing (opcode 0xA5, 0D 08 / 30 prefix, checksums) is in ../../captures/aucar_runtime/field_20261210_can_protocol/SUMMARY.md "Frame / checksum (SoC side)".
