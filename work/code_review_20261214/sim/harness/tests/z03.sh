# TEST ONLY: Z03 rerun with the corrected offscreen_key_words check of zxwtest.
. /share/tests/common.sh
base_setup
mark Z03
modprobe zxw-io; sleep 1
/share/tools/zxwtest events 500 > /tmp/ev.txt 2>&1; rc=$?
cat /tmp/ev.txt
[ $rc = 0 ] && [ $(san_count Z03) = 0 ] && res Z03 PASS "$(grep -c PASS /tmp/ev.txt) checks pass, 0 sanitizer" || res Z03 FAILED "rc=$rc $(grep FAILED /tmp/ev.txt | tr '\n' ';') san=$(san_count Z03)"
