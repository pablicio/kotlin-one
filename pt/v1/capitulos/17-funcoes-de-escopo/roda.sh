#!/bin/sh
# Kotlin One, capítulo 17-funcoes-de-escopo
# Rode dentro do contêiner do livro (veja o README).
K_HOME="${K:-/opt/kotlinc}"
set -e
kotlinc *.kt -include-runtime -d escopo.jar && java -cp escopo.jar EscopoKt
# trechos da edição ampliada
cd novos
kotlinc Escopo.kt -d classes && java -cp "classes:$K_HOME/lib/kotlin-stdlib.jar" EscopoKt
cd ..
