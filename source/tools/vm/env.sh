# Sourced by tools/vm/*.sh (inside the gt6-dev VM).
REPO_ROOT=${REPO_ROOT:-$(cd "$(dirname "${BASH_SOURCE[0]}")/../.." && pwd)}; GT6=${GT6:-$REPO_ROOT}
GT6_SHARE=${GT6_SHARE:-/Volumes/stuff/virtual-machines/gt6-dev-share}
OTATOOLS=${OTATOOLS:-/opt/otatools}
PY=${PY:-/opt/gt6-venv/bin/python}
export GT6 GT6_SHARE OTATOOLS PY
export PATH="$OTATOOLS/javabin:$OTATOOLS/bin:$PATH"
export PROTOCOL_BUFFERS_PYTHON_IMPLEMENTATION=python
[ -x "$OTATOOLS/bin/delta_generator" ] || { echo "missing $OTATOOLS (run tools/vm/provision.sh)" >&2; exit 1; }
