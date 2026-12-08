#!/bin/sh
# Kotlin One, capítulo 25-a-carta-da-lurdes
# Rode dentro do contêiner do livro (veja o README).
K_HOME="${K:-/opt/kotlinc}"
set -e
kotlinc *.kt -cp $K_HOME/lib/kotlin-test.jar -include-runtime -d carta.jar
java -cp carta.jar CartaKt
java -cp "carta.jar:$K_HOME/lib/kotlin-test.jar" TesteCartaKt
# trechos da edição ampliada
cd novos
kotlinc Texto.kt -d classes && java -cp "classes:$K_HOME/lib/kotlin-stdlib.jar" TextoKt
cd ..
