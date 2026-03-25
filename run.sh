#!/usr/bin/env bash
set -euo pipefail

ROOT_DIR="$(cd "$(dirname "${BASH_SOURCE[0]}")" && pwd)"
OUT_DIR="$ROOT_DIR/out"
SQLITE_JDBC_JAR="/usr/share/java/sqlite-jdbc.jar"
SLF4J_API_JAR="/usr/share/java/slf4j-api.jar"
SLF4J_SIMPLE_JAR="/usr/share/java/slf4j-simple.jar"
CLASSPATH="$OUT_DIR:$SQLITE_JDBC_JAR:$SLF4J_API_JAR:$SLF4J_SIMPLE_JAR"

if [ ! -d "$OUT_DIR" ]; then
  echo "Project is not built yet. Running build first..."
  "$ROOT_DIR/build.sh"
fi

java -cp "$CLASSPATH" booksys.BookSysApp
