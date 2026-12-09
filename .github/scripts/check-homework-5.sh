#!/usr/bin/env bash
set -euo pipefail

course="${1:?Нужна папка курса}"
submission="${2:?Нужна папка решения}"
base="${3:?Нужен коммит курса}"
project="$course/lesson5/homework"
src="$submission/lesson5/homework/src"
[[ -f "$project/build.gradle.kts" && -s "$project/test/01_FindClubTest.kt" ]] || {
  echo 'ДЗ 5 ещё не опубликовано в целевой ветке курса.' >&2
  exit 1
}

changed=$(mktemp)
trap 'rm -f -- "$changed"' EXIT
git -C "$submission" diff --no-renames --name-only -z "$base" HEAD -- > "$changed"
if [[ ! -s "$changed" ]]; then
  echo 'В PR нет изменений для проверки.' >&2
  exit 1
fi
while IFS= read -r -d '' file; do
  case "$file" in
    lesson5/homework/src/*.kt) ;;
    *) printf 'Лишний файл в PR: %s\nОставь только Kotlin-файлы в lesson5/homework/src/.\n' "$file" >&2; exit 1 ;;
  esac
done < "$changed"

for dir in "$submission" "$submission/lesson5" "$submission/lesson5/homework" "$src"; do
  if [[ ! -d "$dir" || -L "$dir" ]]; then
    echo 'Не найдена обычная папка lesson5/homework/src в PR.' >&2
    exit 1
  fi
done
if [[ -z "$(find "$src" -type f -name '*.kt' -print -quit)" || -n "$(find "$src" ! -type d ! \( -type f -name '*.kt' \) -print -quit)" ]]; then
  echo 'В lesson5/homework/src должны быть только обычные Kotlin-файлы.' >&2
  exit 1
fi

# Replace only src in the isolated checkout. The tests and build stay from the course.
rm -rf -- "$project/src"
mkdir -p -- "$project/src"
cp -R -- "$src/." "$project/src/"
