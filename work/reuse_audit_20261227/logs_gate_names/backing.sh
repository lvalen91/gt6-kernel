cd ~/gt6-gki-study/ack; C=58e1a36bc54c
show() { git show $C:$1 | awk -v s="$2" -v e="$3" 'NR>=s && NR<=e {print NR"\t"$0}'; }
echo "## places that set backing_file"; git grep -nE 'backing_file\s*=|backing_path\s*=|dentry_open' $C -- fs/fuse
echo "## fuse_backing_open"; n=$(git show $C:fs/fuse/backing.c | grep -n '^int fuse_backing_open' | cut -d: -f1); show fs/fuse/backing.c $n $((n+65))
echo "## fuse_open_backing"; n=$(git show $C:fs/fuse/fuse_bpf_backing.c | grep -n '^int fuse_open_backing' | cut -d: -f1); show fs/fuse/fuse_bpf_backing.c $n $((n+50))
echo "## fuse_handle_backing"; n=$(git show $C:fs/fuse/fuse_bpf_backing.c | grep -n '^int fuse_handle_backing' | cut -d: -f1); show fs/fuse/fuse_bpf_backing.c $n $((n+50))
echo "## vfs_iter_write"; n=$(git show $C:fs/read_write.c | grep -n '^ssize_t vfs_iter_write' | cut -d: -f1); show fs/read_write.c $n $((n+45))
echo "## nvmem sysfs write attribute"; git grep -nE 'reg_write|bin_attr_nvmem_write|root_only' $C -- drivers/nvmem/core.c | head -40
echo "## NVMEM options"; grep -E 'NVMEM' ~/gt6_work/kleaf/out/gki_gt6/dist/kernel_aarch64_dot_config | grep -v '^#'; grep -E 'NVMEM|QFPROM' ~/gt6_work/kleaf/out/gt6/dist/gt6_aarch64_dot_config | grep -v '^#'
