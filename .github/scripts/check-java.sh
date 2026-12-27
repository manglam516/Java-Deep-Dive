#!/usr/bin/env bash
set -euo pipefail

output=$(mktemp -d)
trap 'rm -rf "$output"' EXIT
compiled=0
tested=0

find modules -type f -name '*.java' -print0 > "$output/sources"
while IFS= read -r -d '' source; do
  if [[ ! "$source" =~ ^modules/[^/]+/examples/[^/]+/[^/]+\.java$ ]]; then
    printf 'Java source outside an example directory: %s\n' "$source" >&2
    exit 1
  fi
done < "$output/sources"

find modules -type d -path '*/examples/*' -prune -print0 > "$output/examples"
while IFS= read -r -d '' example; do
  sources=()
  while IFS= read -r -d '' source; do
    sources+=("$source")
  done < <(find "$example" -maxdepth 1 -type f -name '*.java' -print0)

  if [[ ${#sources[@]} -eq 0 ]]; then
    echo "No Java source files in $example" >&2
    exit 1
  fi

  classes="$output/$compiled"
  mkdir "$classes"
  javac --release 21 -d "$classes" "${sources[@]}"
  printf 'Compiled %s\n' "$example"
  compiled=$((compiled + 1))

  if [[ -f "$example/ExampleTest.java" ]]; then
    java -ea -cp "$classes" ExampleTest
    printf 'Tested %s\n' "$example"
    tested=$((tested + 1))
  fi
done < "$output/examples"

if [[ "$compiled" -eq 0 ]]; then
  echo 'Compilation skipped: no Java examples yet.'
else
  printf 'Compiled %s example directories.\n' "$compiled"
fi

if [[ "$tested" -eq 0 ]]; then
  echo 'Example tests skipped: no ExampleTest.java entry points yet.'
else
  printf 'Ran tests for %s example directories.\n' "$tested"
fi
