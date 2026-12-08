#!/bin/sh
# Kotlin One volume 2, 02-a-bancada
# Projeto no estado do fim do capítulo. Rode dentro da bancada.
RAIZ=$(cd "$(dirname "$0")" && pwd)
set -e
cd "$RAIZ"
echo "Construa a bancada: docker build -t valefundo-bancada ."
