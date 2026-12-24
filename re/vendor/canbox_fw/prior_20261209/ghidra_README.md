# Ghidra 12.2 headless decompilation of simplecanupdate_dec_minus1.bin
Import: BinaryLoader, ARM:LE:32:Cortex, base 0x08001000. The pre-script scripts/CanPre.java supplies these items: FLASH_APP read-only (constant propagation), SRAM 0x20000000/64K,
PERIPH 0x40000000 (volatile), SCS 0xE000E000; labels for the STM32F1 peripherals; functions from the vector table, the CAN RX tables (CAN1rx_XXX, CAN2rx_XXX),
the UART inbound table (UARTcmd_XX), and the known helpers. The post-script scripts/CanPost.java makes a function at each aligned code pointer. It decompiles all functions into fn/*.c, all.c, and index.tsv.
To run the analysis again, use this command: analyzeHeadless <proj> canfw -import <bin> -processor ARM:LE:32:Cortex -loader BinaryLoader -loader-baseAddr 0x08001000 -scriptPath scripts -preScript CanPre.java -postScript CanPost.java <outdir> -deleteProject
