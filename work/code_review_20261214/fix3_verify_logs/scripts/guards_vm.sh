#!/bin/bash
# V1.6 VM guards and shellcheck. No write outside build-verify4.
SC=~/kernel/review/build-verify4/sc; IN=~/kernel/review/build-verify4/in/linux-6.18
cd $SC || exit 1
echo "== sha256 of the copied scripts"; sha256sum *.sh
echo "== shellcheck $(shellcheck --version | sed -n 2p)"
for f in rebuild.sh check_equal.sh install_vm.sh mkpatch_vm.sh patch_check.sh dts_test.sh; do shellcheck "$f"; echo "SHELLCHECK $f exit=$?"; bash -n "$f"; echo "BASH-N $f exit=$?"; done
echo "== shellcheck with the disable directives removed (to see what they hide)"
for f in rebuild.sh mkpatch_vm.sh patch_check.sh; do sed '/# shellcheck disable=/d' "$f" > /tmp/.v4_$f; shellcheck -f gcc /tmp/.v4_$f | sed "s#/tmp/.v4_##"; echo "SHELLCHECK-NODIRECTIVE $f exit=${PIPESTATUS[0]}"; rm -f /tmp/.v4_$f; done
echo "== working-copy status lines of ~/kernel/trees/ack-6.18 before the guard tests: $(git -C ~/kernel/trees/ack-6.18 status --short | wc -l)"
echo "-- install_vm.sh <src> ~/kernel/trees/ack-6.18"; bash install_vm.sh $IN ~/kernel/trees/ack-6.18; echo "exit=$?"
echo "-- install_vm.sh <src> ~/kernel/build-ack618-lt8911"; bash install_vm.sh $IN ~/kernel/build-ack618-lt8911; echo "exit=$?"
echo "-- mkpatch_vm.sh ~/kernel/trees/ack-6.18 ..."; bash mkpatch_vm.sh ~/kernel/trees/ack-6.18 $IN/0003-media-i2c-add-pr2000-and-lt8918.patch $IN ~/kernel/review/build-verify4/x.patch; echo "exit=$? out_patch_created=$([ -f ~/kernel/review/build-verify4/x.patch ] && echo yes || echo no)"
echo "-- mkpatch_vm.sh on verify4 (all 10 patches applied; paths not in the HEAD state)"; bash mkpatch_vm.sh ~/kernel/review/verify4 $IN/0003-media-i2c-add-pr2000-and-lt8918.patch $IN ~/kernel/review/build-verify4/x.patch; echo "exit=$? out_patch_created=$([ -f ~/kernel/review/build-verify4/x.patch ] && echo yes || echo no)"
echo "-- dts_test.sh ~/kernel/trees/ack-6.18 <valid build dir>"; bash dts_test.sh ~/kernel/trees/ack-6.18 ~/kernel/review/build-verify4/gcc-y; echo "exit=$?"
echo "-- dts_test.sh <valid worktree> ~/kernel/build-ack618-lt8911, with mkdir replaced by a stub that prints the call"
mkdir() { echo "STUB-MKDIR-CALLED $*" | sed "s#$HOME#~#"; }; export -f mkdir
bash dts_test.sh ~/kernel/review/verify4 ~/kernel/build-ack618-lt8911 2>&1 | sed "s#$HOME#~#"; echo "exit=${PIPESTATUS[0]}"
unset -f mkdir
echo "== working-copy status lines of ~/kernel/trees/ack-6.18 after the guard tests: $(git -C ~/kernel/trees/ack-6.18 status --short | wc -l)"
echo "== nproc in the VM (rebuild.sh line 50 uses -j\$(nproc)): $(nproc)"
