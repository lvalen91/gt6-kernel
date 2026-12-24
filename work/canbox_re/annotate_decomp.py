#!/usr/bin/env python3
# SPDX-License-Identifier: GPL-2.0-only
"""Replace Ghidra DAT_080xxxxx literal-pool names with their 32-bit value.

Usage: annotate_decomp.py <fw.bin> <decomp.c> <out.c>
fw.bin is the decoded CAN-box image, load address 0x08001000.
An operand "&DAT_080xxxxx" is the address of the literal, not its value.
The script keeps it and adds the address and the value in a comment.
"""
import re
import struct
import sys

BASE = 0x08001000
PERIPH = {
    0x40000000: 'TIM2', 0x40000400: 'TIM3', 0x40000800: 'TIM4', 0x40000C00: 'TIM5',
    0x40001000: 'TIM6', 0x40001400: 'TIM7', 0x40002800: 'RTC', 0x40002C00: 'WWDG',
    0x40003000: 'IWDG', 0x40003800: 'SPI2', 0x40003C00: 'SPI3', 0x40004400: 'USART2',
    0x40004800: 'USART3', 0x40004C00: 'UART4', 0x40005000: 'UART5', 0x40005400: 'I2C1',
    0x40005800: 'I2C2', 0x40006400: 'CAN1', 0x40006800: 'CAN2', 0x40006C00: 'BKP',
    0x40007000: 'PWR', 0x40007400: 'DAC', 0x40010000: 'AFIO', 0x40010400: 'EXTI',
    0x40010800: 'GPIOA', 0x40010C00: 'GPIOB', 0x40011000: 'GPIOC', 0x40011400: 'GPIOD',
    0x40011800: 'GPIOE', 0x40012400: 'ADC1', 0x40012800: 'ADC2', 0x40012C00: 'TIM1',
    0x40013000: 'SPI1', 0x40013800: 'USART1', 0x40020000: 'DMA1', 0x40020400: 'DMA2',
    0x40021000: 'RCC', 0x40022000: 'FLASH', 0x40023000: 'CRC',
}


def name(v):
    for b, n in PERIPH.items():
        if b <= v < b + 0x400:
            return n if v == b else '%s+0x%x' % (n, v - b)
    return None


def main():
    d = open(sys.argv[1], 'rb').read()
    src = open(sys.argv[2]).read()

    def rep(m):
        a = int(m.group(2), 16)
        off = a - BASE
        if off < 0 or off + 4 > len(d):
            return m.group(0)
        v = struct.unpack_from('<I', d, off)[0]
        n = name(v)
        if m.group(1):
            # Address-of operand: keep the address (for example a table base).
            return '%s/*=0x%08x, holds 0x%08x%s*/' % (m.group(0), a, v, ' ' + n if n else '')
        return '0x%08x%s' % (v, '/*%s*/' % n if n else '')

    out = re.sub(r'(&\s*)?_?DAT_(080[0-9a-f]{5})', rep, src)
    open(sys.argv[3], 'w').write(out)


if __name__ == '__main__':
    main()
