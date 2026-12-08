#!/bin/sh
# Kotlin One volume 2, 03-o-gradle-sem-medo
# Projeto no estado do fim do capítulo. Rode dentro da bancada.
RAIZ=$(cd "$(dirname "$0")" && pwd)
set -e
cd "$RAIZ/ensaio"
./gradlew run
