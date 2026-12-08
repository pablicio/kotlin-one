#!/bin/sh
# Kotlin One, capítulo 28-a-lista-da-assembleia
# Rode dentro do contêiner do livro (veja o README).
K_HOME="${K:-/opt/kotlinc}"
set -e
kotlinc *.kt -include-runtime -d lista.jar && java -cp lista.jar ListaKt
# trechos da edição ampliada
cd novos
kotlinc Ordem.kt -d classes && java -cp "classes:$K_HOME/lib/kotlin-stdlib.jar" OrdemKt
cd ..
