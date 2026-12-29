#!/bin/bash
# Round 8 (macpro): checkpatch and git mailinfo of F0006-F0008, the GKI order check in a clean
# worktree (F0001-F0008 and K0001, each file name in order), then F0001-F0004 and F0006-F0008
# on wt8a and wt8b (D74 item 2 and rows S2, S7, S8). No commit.
set -uo pipefail
T=~/gt6-gki-study/ack
S=/mnt/ram/gt6_r8
rc=0
cd "$S/wtf" || exit 1
for p in "$S"/patches/F000[1-4]-*.patch "$S"/patches/F000[678]-*.patch; do
	echo "=== checkpatch --strict $(basename "$p")"
	PATH=$S/venv/bin:$PATH scripts/checkpatch.pl --strict --show-types "$p"
	echo "checkpatch rc=$?"
done
for p in "$S"/patches/F000[678]-*.patch; do
	git mailinfo /dev/null /dev/null < "$p" || rc=1
done
echo "=== GKI order in a clean worktree"
git checkout -q -- . && git clean -fdq
echo "wtf HEAD $(git rev-parse HEAD), status lines $(git status --porcelain | wc -l)"
for p in "$S"/patches/F000[1-8]-*.patch "$S"/patches/K0001-*.patch; do
	if git apply --check "$p" && git apply "$p"; then echo "APPLY OK gki $(basename "$p")"; else echo "APPLY FAILED gki $(basename "$p")"; rc=1; fi
done
for v in 8a 8b; do
	cd "$S/wt$v" || exit 1
	for p in "$S"/patches/F000[1-4]-*.patch "$S"/patches/F000[678]-*.patch; do
		if git apply --check "$p" && git apply "$p"; then echo "APPLY OK wt$v $(basename "$p") $(sha256sum "$p" | cut -c1-16)"; else echo "APPLY FAILED wt$v $(basename "$p")"; rc=1; fi
	done
	echo "wt$v changed or new files: $(git status --porcelain | wc -l), HEAD $(git rev-parse HEAD)"
	for f in drivers/gpu/drm/msm/adreno/a6xx_gpu.c drivers/firmware/qcom/qcom_scm.c drivers/firmware/qcom/qcom_scm.h \
		include/linux/firmware/qcom/qcom_scm.h sound/soc/codecs/wcd937x-sdw.c drivers/soundwire/debugfs.c \
		drivers/scsi/scsi_ioctl.c fs/debugfs/file.c; do
		if cmp -s "$f" "$S/wtf/$f"; then echo "EQ gki/wt$v $f"; else echo "DIFF gki/wt$v $f"; rc=1; fi
	done
done
echo "--- users of the removed names in wt8a and wt8b"
for v in 8a 8b; do
	cd "$S/wt$v" || exit 1
	grep -rnE "a7xx_cx_mem_init|a7xx_sw_fuse_violation_irq|qcom_scm_gpu_init_regs|QCOM_SCM_GPU_|QCOM_SCM_SVC_GPU" --include=*.c --include=*.h drivers include
	echo "wt$v grep rc=$?"
done
git -C "$T" worktree remove --force "$S/wtf"
echo "git worktree remove wtf rc=$?"
echo "m3 done rc=$rc"
exit $rc
