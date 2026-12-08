#!/bin/sh
# Kotlin One, capítulo 26-objetos
# Rode dentro do contêiner do livro (veja o README).
K_HOME="${K:-/opt/kotlinc}"
set -e
kotlinc *.kt -include-runtime -d objetos.jar && java -cp objetos.jar ListaKt
# trechos da edição ampliada
cd novos
kotlinc Objetos.kt -d classes && java -cp "classes:$K_HOME/lib/kotlin-stdlib.jar" ObjetosKt
cd ..
