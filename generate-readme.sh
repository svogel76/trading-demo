#!/usr/bin/env bash
set -euo pipefail

# Basisverzeichnis (Ordner dieses Skripts)
BASE_DIR="$(cd "$(dirname "${BASH_SOURCE[0]}")" && pwd)"

TEMPLATE="${BASE_DIR}/docs/README.template.md"
OUTPUT="${BASE_DIR}/README.md"

if [[ ! -f "$TEMPLATE" ]]; then
  echo "Template nicht gefunden: $TEMPLATE"
  exit 1
fi

echo "Generiere README.md aus Template…"

# Version aus Maven lesen
if command -v mvn >/dev/null 2>&1; then
  VERSION="$(mvn -q -Dexec.cleanupDaemonThreads=false \
    help:evaluate -Dexpression=project.version -DforceStdout 2>/dev/null || echo "UNKNOWN")"
else
  VERSION="UNKNOWN"
fi

GENERATED_AT="$(date +"%Y-%m-%d %H:%M:%S")"

# Platzhalter ersetzen
sed \
  -e "s/{{version}}/${VERSION}/g" \
  -e "s/{{generated_at}}/${GENERATED_AT}/g" \
  "$TEMPLATE" > "$OUTPUT"

echo "README.md generiert:"
echo " - Version: $VERSION"
echo " - Datum:   $GENERATED_AT"
echo " - Datei:   $OUTPUT"