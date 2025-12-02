#!/usr/bin/env bash
set -euo pipefail

PUML_FILE="docs/diagrama_clases_lactario.puml"
OUT_DIR="docs"

if ! command -v plantuml >/dev/null 2>&1; then
  echo "ERROR: plantuml no está instalado en PATH." >&2
  echo "Instala con: sudo apt update && sudo apt install -y plantuml" >&2
  exit 1
fi

if [ ! -f "$PUML_FILE" ]; then
  echo "ERROR: No existe $PUML_FILE" >&2
  exit 1
fi

echo "Generando PNG desde $PUML_FILE ..."
plantuml -tpng -o . "$PUML_FILE"

# PlantUML por defecto coloca el PNG junto al archivo fuente si -o .
PNG_FILE="docs/diagrama_clases_lactario.png"
if [ -f "$PNG_FILE" ]; then
  echo "OK: Archivo generado -> $PNG_FILE"
else
  echo "ADVERTENCIA: No se encontró PNG esperado. Revisa salida de plantuml." >&2
fi
