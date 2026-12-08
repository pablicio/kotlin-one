#!/bin/sh
# Kotlin One, capítulo 21-arquivos
# Rode dentro do contêiner do livro (veja o README).
K_HOME="${K:-/opt/kotlinc}"
set -e
kotlinc Arquivos.kt -d classes && java -cp "classes:$K_HOME/lib/kotlin-stdlib.jar" ArquivosKt
kotlinc Status.kt -d status
# falha: o split("\n") deixa o \r grudado no status
java -cp "status:$K_HOME/lib/kotlin-stdlib.jar" StatusKt || echo "(erro esperado: o capítulo mostra esta falha)"
javac -d split Split.java && java -cp split Split
