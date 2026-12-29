#!/usr/bin/env python3
"""Round 8 (D74): the source edits of patches F0006, F0007 and F0008.

Usage: f_edit.py TREE S2|S8|S7
TREE has patches F0001-F0004. Each edit must match exactly one time.
"""
import sys


def edit(path, pairs):
    with open(path, encoding="utf-8") as f:
        text = f.read()
    for old, new in pairs:
        if text.count(old) != 1:
            sys.exit("%s: %d matches for %r" % (path, text.count(old), old[:60]))
        text = text.replace(old, new)
    with open(path, "w", encoding="utf-8") as f:
        f.write(text)


def cut(path, first, last):
    """Delete the lines from the line that equals first to the line that
    equals last, and one empty line after it."""
    with open(path, encoding="utf-8") as f:
        lines = f.read().split("\n")
    if lines.count(first) != 1:
        sys.exit("%s: %d matches for %r" % (path, lines.count(first), first))
    a = lines.index(first)
    b = lines.index(last, a)
    if lines[b + 1] != "":
        sys.exit("%s: no empty line after %r" % (path, last))
    del lines[a:b + 2]
    with open(path, "w", encoding="utf-8") as f:
        f.write("\n".join(lines))


tree, row = sys.argv[1:3]
if row == "S2":
    p = tree + "/drivers/gpu/drm/msm/adreno/a6xx_gpu.c"
    edit(p, [("A6XX_RBBM_INT_0_MASK_TSBWRITEERROR | \\\n"
              "\t\t       A6XX_RBBM_INT_0_MASK_SWFUSEVIOLATION)\n",
              "A6XX_RBBM_INT_0_MASK_TSBWRITEERROR)\n"),
             ("\tif (status & A6XX_RBBM_INT_0_MASK_SWFUSEVIOLATION)\n"
              "\t\ta7xx_sw_fuse_violation_irq(gpu);\n\n", "")])
    cut(p, "static void a7xx_sw_fuse_violation_irq(struct msm_gpu *gpu)", "}")
elif row == "S8":
    p = tree + "/drivers/scsi/scsi_ioctl.c"
    edit(p, [("\t/* root can do any command. */\n"
              "\tif (capable(CAP_SYS_RAWIO))\n"
              "\t\treturn true;\n\n", ""),
             (" * Only a subset of commands are allowed for unprivileged users. Commands used\n"
              " * to format the media, update the firmware, etc. are not permitted.\n",
              " * Only a subset of commands are allowed, also for root. Commands used to\n"
              " * format the media, update the firmware, etc. are not permitted.\n")])
elif row == "S7":
    p = tree + "/fs/debugfs/file.c"
    edit(p, [("\t\t\t       const struct file_operations *real_fops)\n{\n"
              "\tif ((inode->i_mode & 07777 & ~0444) == 0 &&\n",
              "\t\t\t       const struct file_operations *real_fops)\n{\n"
              "\t/* Some files write hardware registers. Permit read access only. */\n"
              "\tif (filp->f_mode & FMODE_WRITE)\n"
              "\t\treturn -EPERM;\n\n"
              "\tif ((inode->i_mode & 07777 & ~0444) == 0 &&\n")])
else:
    sys.exit("unknown row: " + row)
