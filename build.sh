#!/usr/bin/env bash
set -euo pipefail

ROOT_DIR="$(cd "$(dirname "${BASH_SOURCE[0]}")" && pwd)"
OUT_DIR="$ROOT_DIR/out"
SQLITE_JDBC_JAR="/usr/share/java/sqlite-jdbc.jar"
SLF4J_API_JAR="/usr/share/java/slf4j-api.jar"
SLF4J_SIMPLE_JAR="/usr/share/java/slf4j-simple.jar"
CLASSPATH="$SQLITE_JDBC_JAR:$SLF4J_API_JAR:$SLF4J_SIMPLE_JAR"

rm -rf "$OUT_DIR"
mkdir -p "$OUT_DIR"

javac -cp "$CLASSPATH" -d "$OUT_DIR" $(find "$ROOT_DIR/src" -name "*.java" | sort)

echo "Build complete. Classes written to $OUT_DIR"
