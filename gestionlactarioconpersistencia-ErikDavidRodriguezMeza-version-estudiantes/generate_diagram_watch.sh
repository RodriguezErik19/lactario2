#!/usr/bin/env bash
# Observa cambios en el archivo PlantUML y regenera PNG automáticamente.
# Requiere: plantuml instalado. Uso:
#   bash generate_diagram_watch.sh
# Salir con Ctrl+C.

set -euo pipefail
PUML="docs/diagrama_clases_lactario.puml"
PNG="docs/diagrama_clases_lactario.png"
INTERVAL=2

if ! command -v plantuml >/dev/null 2>&1; then
  echo "ERROR: plantuml no está instalado. Instala con: sudo apt update && sudo apt install -y plantuml" >&2
  exit 1
fi

if [ ! -f "$PUML" ]; then
  echo "ERROR: No existe $PUML" >&2
  exit 1
fi

last_checksum=""

echo "Watching $PUML (intervalo ${INTERVAL}s). Ctrl+C para salir."
while true; do
  checksum=$(sha1sum "$PUML" | awk '{print $1}')
  if [ "$checksum" != "$last_checksum" ]; then
    echo "Cambio detectado. Regenerando PNG..."
    plantuml -tpng -o . "$PUML" || echo "Fallo al generar PNG" >&2
    if [ -f "$PNG" ]; then
      echo "Generado: $PNG ($(date +%H:%M:%S))"
    fi
    last_checksum="$checksum"
  fi
  sleep "$INTERVAL"
done
