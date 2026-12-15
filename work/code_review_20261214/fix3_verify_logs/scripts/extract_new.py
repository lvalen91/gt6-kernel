import sys
patch, path = sys.argv[1], sys.argv[2]
lines = open(patch).read().split('\n')
out = []; on = False
for i, l in enumerate(lines):
    if l.startswith('diff --git '):
        on = l.endswith(' b/' + path)
        continue
    if on and l.startswith('+') and not l.startswith('+++'):
        out.append(l[1:])
sys.stdout.write('\n'.join(out) + '\n')
