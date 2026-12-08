#!/bin/sh
# Kotlin One, capítulo 13-colecoes
# Rode dentro do contêiner do livro (veja o README).
K_HOME="${K:-/opt/kotlinc}"
set -e
kotlinc *.kt -include-runtime -d colecoes.jar && java -cp colecoes.jar AssembleiaKt
# trechos da edição ampliada
cd novos
kotlinc Lote.kt -d classes
# falha: lote[7] numa lista de quatro
java -cp "classes:$K_HOME/lib/kotlin-stdlib.jar" LoteKt || echo "(erro esperado: o capítulo mostra esta falha)"
cd ..
