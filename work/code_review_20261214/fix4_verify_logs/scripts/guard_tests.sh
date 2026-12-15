#!/bin/bash
# Guard tests of the fix4 generator scripts on scratch copies. Fake HOME, stub tools.
V5=$1; G=$V5/tree/linux-6.18/drivers/media/i2c/generator
FH=$V5/fakehome; rm -rf "$FH" "$V5/stub" "$V5/calls.txt"; mkdir -p "$FH/kernel/build-ack618-lt8911" "$FH/kernel/review/wt" "$FH/kernel/review/bd" "$V5/stub"
echo "## T5.1 dts_test.sh: forbidden build dir ~/kernel/build-ack618-lt8911 (fake HOME), stub mkdir"
cat > "$V5/stub/mkdir" <<'S'
#!/bin/bash
echo "STUB mkdir $*" >> "$CALLS"
S
chmod +x "$V5/stub/mkdir"
export CALLS=$V5/calls.txt
( export HOME=$FH PATH=$V5/stub:$PATH; mkdir() { echo "STUBFN mkdir $*" >> "$CALLS"; }; export -f mkdir
  bash "$G/dts_test.sh" "$FH/kernel/review/wt" "$FH/kernel/build-ack618-lt8911" ); echo "exit=$?"
echo "mkdir calls: $(grep -c . "$CALLS" 2>/dev/null || echo 0)"; cat "$CALLS" 2>/dev/null
echo "camtest dir exists: $([ -e "$FH/kernel/build-ack618-lt8911/camtest" ] && echo yes || echo no)"
echo "## T5.1b dts_test.sh: forbidden worktree path, allowed build dir"
rm -f "$CALLS"
( export HOME=$FH; mkdir() { echo "STUBFN mkdir $*" >> "$CALLS"; }; export -f mkdir
  bash "$G/dts_test.sh" "$FH/kernel/build-ack618-lt8911" "$FH/kernel/review/bd" ); echo "exit=$?"
echo "mkdir calls: $(grep -c . "$CALLS" 2>/dev/null || echo 0)"
echo "## T5.1c dts_test.sh: path with .. that resolves outside review"
mkdir -p "$FH/kernel/review/x"
( export HOME=$FH; mkdir() { echo "STUBFN mkdir $*" >> "$CALLS"; }; export -f mkdir
  bash "$G/dts_test.sh" "$FH/kernel/review/wt" "$FH/kernel/review/x/../../build-ack618-lt8911" ); echo "exit=$?"
echo "mkdir calls: $(grep -c . "$CALLS" 2>/dev/null || echo 0)"
echo "## T5.2 rebuild.sh with 2 arguments"
OUT=$V5/rb_out2; rm -rf "$OUT"
bash "$G/rebuild.sh" "$OUT" kernel/review/wt > "$V5/rb.out" 2> "$V5/rb.err"; echo "exit=$?"
echo "stdout:"; cat "$V5/rb.out"; echo "stderr:"; cat "$V5/rb.err"
echo "out dir exists: $([ -e "$OUT" ] && echo yes || echo no)"
echo "## T5.2b rebuild.sh --install with 2 arguments (must not write project files; scratch copy only)"
bash "$G/rebuild.sh" --install kernel/review/wt > /dev/null 2>&1; echo "exit=$?"
echo "## T5.2c rebuild.sh with 0 arguments"; bash "$G/rebuild.sh" >/dev/null 2>&1; echo "exit=$?"
echo "## T5.3 rebuild.sh -j value with stub limactl, stub nproc, stub make"
for np in 10 8 4 1; do
cat > "$V5/stub/limactl" <<'S'
#!/bin/bash
if [ "$1" = copy ]; then echo "STUB limactl copy" >> "$CALLS"; exit 0; fi
if [ "$1" = shell ]; then shift 3; [ "$2" = -lc ] && set -- "$1" -c "${@:3}"; exec "$@"; fi
exit 9
S
printf '#!/bin/bash\necho %s\n' "$np" > "$V5/stub/nproc"
printf '#!/bin/bash\necho "STUB make $*" >> "$CALLS"\n' > "$V5/stub/make"
rm -f "$V5/stub/mkdir"; chmod +x "$V5/stub/"*
rm -f "$CALLS"
( export HOME=$FH PATH=$V5/stub:$PATH; bash "$G/rebuild.sh" "$V5/rb_outj" kernel/review/wt kernel/review/bd t >/dev/null 2>&1 ); rc=$?
echo "nproc=$np exit=$rc make_j=$(grep -o -- ' -j[0-9]*' "$CALLS" | tr -d ' ')"
done
echo "## T5.3b rebuild.sh forbidden VM paths"
for p in "kernel/build-ack618-lt8911" "kernel/trees/ack-6.18" "kernel/review/../trees/ack-6.18" "/abs/path"; do
 rm -f "$CALLS"; rm -rf "$V5/rb_outf"
 ( export HOME=$FH PATH=$V5/stub:$PATH; bash "$G/rebuild.sh" "$V5/rb_outf" kernel/review/wt "$p" >/dev/null 2>"$V5/rb.err" ); rc=$?
 echo "B=$p exit=$rc msg=$(head -1 "$V5/rb.err") out_dir=$([ -e "$V5/rb_outf" ] && echo yes || echo no) calls=$(grep -c . "$CALLS" 2>/dev/null || echo 0)"
done
