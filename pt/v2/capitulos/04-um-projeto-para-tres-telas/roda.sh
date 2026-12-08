#!/bin/sh
# Kotlin One volume 2, 04-um-projeto-para-tres-telas
# Projeto no estado do fim do capítulo. Rode dentro da bancada.
RAIZ=$(cd "$(dirname "$0")" && pwd)
set -e
cd "$RAIZ/valefundo"
./gradlew :shared:allTests :androidApp:assembleDebug :shared:compileKotlinIosArm64
