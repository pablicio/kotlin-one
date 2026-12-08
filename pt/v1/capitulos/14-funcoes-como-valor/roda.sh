#!/bin/sh
# Kotlin One, capítulo 14-funcoes-como-valor
# Rode dentro do contêiner do livro (veja o README).
K_HOME="${K:-/opt/kotlinc}"
set -e
kotlinc *.kt -include-runtime -d resumo.jar && java -cp resumo.jar ResumoKt
# trechos da edição ampliada
cd novos
kotlinc Regra.kt -d classes && java -cp "classes:$K_HOME/lib/kotlin-stdlib.jar" RegraKt
cd ..
