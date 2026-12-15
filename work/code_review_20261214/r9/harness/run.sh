#!/bin/bash
# usage: run.sh <command id> <shell command>
# Run the command on the host. Save stdout and stderr to logs/<id>.log.
# Replace the VM account name, the host user name and person names in the log.
# Add the row "id | command | exit code | log" to commands.tsv.
F=$(cd "$(dirname "$0")/.." && pwd)
id=$1; shift
# The VM home dir name can be different from the VM account name.
VH=$(limactl shell gt6-dev -- bash -lc 'basename "$HOME"' 2>/dev/null)
VU=$(limactl shell gt6-dev -- id -un 2>/dev/null)
HU=$(id -un)
san() {
	sed -e "s/${VH:-NO_VM_HOME}/<VM-USER>/g" -e "s/${VU:-NO_VM_USER}/<VM-USER>/g" \
		-e "s/$HU/<HOST-USER>/g" \
		-e 's/\(pps_core: Software ver\. [0-9.]* - Copyright [0-9-]* \).*/\1<PERSON-REDACTED>/' \
		-e 's/\(Lock dependency validator: Copyright (c) 2006 Red Hat, Inc., \).*/\1<PERSON-REDACTED>/' \
		-e 's/\(sdhci: Copyright(c) \).*/\1<PERSON-REDACTED>/'
}
bash -c "$*" 2>&1 | san > "$F/logs/$id.log"
rc=${PIPESTATUS[0]}
[ -f "$F/commands.tsv" ] || printf 'command id\tcommand\texit code\tlog\n' > "$F/commands.tsv"
printf '%s\t%s\t%s\tlogs/%s.log\n' "$id" "$(printf '%s' "$*" | tr '\n\t' '  ' | san)" "$rc" "$id" >> "$F/commands.tsv"
echo "rc=$rc log=logs/$id.log"
exit "$rc"
