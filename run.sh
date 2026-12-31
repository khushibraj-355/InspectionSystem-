#!/bin/sh
set -e
cd "$(dirname "$0")"
mkdir -p out
javac -encoding UTF-8 -d out src/*/*.java
if [ "$1" = "test" ]; then
  for input in tests/test*.txt; do
    echo "=== $input ==="
    java -cp out app.Main < "$input"
  done
else
  java -cp out app.Main
fi
