# firmware/simplecan

Scope: the static analysis of the CAN-box MCU firmware simplecanupdate.bin (603G20240818).

| Path | Content |
|---|---|
| CAN_FW_ANALYSIS.md | The firmware specification (primary document for the CAN firmware) |
| simplecanupdate_dec_minus1.bin | The decoded firmware image (CAN_FW_ANALYSIS.md line 3) |
| cv3688_data_ram_0x20000000.bin | The decompressed .data of the firmware |
| ghidra/ | The Ghidra decompile and the detail tables (ghidra/README.md; ghidra/analysis/) |

For the source of the firmware file, refer to ../README.md.
