#!/usr/bin/env sh

set -eu

PROJECT_ROOT=$(CDPATH= cd -- "$(dirname -- "$0")/.." && pwd)
PLANTUML_VERSION=1.2025.0
PLANTUML_SHA256=f37f171fe61ba4522ea469ec5732b8b64defd6b2bf548b75bb94881b5001c1da
PLANTUML_JAR="${PROJECT_ROOT}/target/tools/plantuml-${PLANTUML_VERSION}.jar"
PLANTUML_URL="https://repo.maven.apache.org/maven2/net/sourceforge/plantuml/plantuml/${PLANTUML_VERSION}/plantuml-${PLANTUML_VERSION}.jar"
DIAGRAM_SOURCE="${PROJECT_ROOT}/docs/diagrams/domain-model.puml"
DIAGRAM_DIR="${PROJECT_ROOT}/docs/diagrams"

if [ ! -f "${PLANTUML_JAR}" ]; then
  mkdir -p "$(dirname -- "${PLANTUML_JAR}")"
  curl --retry 2 --retry-all-errors --retry-delay 2 \
    --connect-timeout 30 --max-time 300 -fL \
    "${PLANTUML_URL}" -o "${PLANTUML_JAR}.tmp"
  mv "${PLANTUML_JAR}.tmp" "${PLANTUML_JAR}"
fi

printf '%s  %s\n' "${PLANTUML_SHA256}" "${PLANTUML_JAR}" | sha256sum --check

java -Djava.awt.headless=true -jar "${PLANTUML_JAR}" \
  -tpng -o "${DIAGRAM_DIR}" "${DIAGRAM_SOURCE}"
java -Djava.awt.headless=true -jar "${PLANTUML_JAR}" \
  -tsvg -o "${DIAGRAM_DIR}" "${DIAGRAM_SOURCE}"
