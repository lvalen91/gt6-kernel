#!/bin/sh
# Log lsusb and adb device changes every 2 s.
prev=""
while true; do
	cur="$(lsusb | sort; adb devices -l 2>/dev/null | tail -n +2)"
	if [ "$cur" != "$prev" ]; then
		echo "### $(date -u +%FT%TZ)"; echo "$cur"; prev="$cur"
	fi
	sleep 2
done
