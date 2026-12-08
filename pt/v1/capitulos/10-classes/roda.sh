#!/bin/sh
# Kotlin One, capítulo 10-classes
# Rode dentro do contêiner do livro (veja o README).
K_HOME="${K:-/opt/kotlinc}"
set -e
kotlinc Cota.kt Carta.kt -include-runtime -d carta.jar && java -cp carta.jar CartaKt
# trechos da edição ampliada
cd novos
kotlinc Cota.kt -d classes
# falha: o init recusa a cota 457-A, fora do formato
java -cp "classes:$K_HOME/lib/kotlin-stdlib.jar" CotaKt || echo "(erro esperado: o capítulo mostra esta falha)"
cd ..
