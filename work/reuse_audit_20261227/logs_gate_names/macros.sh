cd ~/gt6-gki-study/ack; C=58e1a36bc54c
echo "## fuse_trace.h"; git show $C:fs/fuse/fuse_trace.h | sed -n '1,85p' | cat -n
echo "## TRACE_DEFINE_ENUM"; git grep -n -A12 'define TRACE_DEFINE_ENUM' $C -- include/trace/stages
echo "## who includes fuse_trace.h with CREATE_TRACE_POINTS"; git grep -n 'CREATE_TRACE_POINTS\|fuse_trace.h' $C -- fs/fuse
echo "## alloc tag"; git grep -n '_alloc_tag_cntr\|struct alloc_tag _alloc_tag' $C -- include kernel mm lib | head -20
echo "## CFI type"; git grep -n '__kcfi_typeid' $C -- include arch/arm64 scripts kernel | head -20
echo "## BPF type"; git grep -n -i 'prog_type_fuse' $C -- . ':!tools' ':!Documentation'
git grep -n -A3 'BPF_PROG_TYPE_FUSE' $C -- include/linux/bpf_types.h; git grep -n '_prog_ops' $C -- kernel/bpf/verifier.c kernel/bpf/syscall.c include/linux/bpf.h | head
echo "## __ATTR_RO"; git show $C:include/linux/sysfs.h | grep -n -A5 'define __ATTR_RO('
echo "## ratelimit"; git show $C:include/linux/ratelimit_types.h | grep -n -A3 'define DEFINE_RATELIMIT_STATE('; git show $C:include/linux/printk.h | grep -n -A9 'define printk_ratelimited('
