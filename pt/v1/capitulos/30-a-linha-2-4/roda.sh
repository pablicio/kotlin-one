#!/bin/sh
# Kotlin One, capítulo 30-a-linha-2-4
# Rode dentro do contêiner do livro (veja o README).
K_HOME="${K:-/opt/kotlinc}"
set -e
kotlinc Versao.kt -include-runtime -d versao.jar && java -jar versao.jar
# trechos da edição ampliada
cd novos
kotlinc Falha.kt Erro.kt -d classes
# falha: o check pede a linha 2.5 de propósito
java -cp "classes:$K_HOME/lib/kotlin-stdlib.jar" FalhaKt || echo "(erro esperado: o capítulo mostra esta falha)"
# falha: error() para sempre
java -cp "classes:$K_HOME/lib/kotlin-stdlib.jar" ErroKt || echo "(erro esperado: o capítulo mostra esta falha)"
cd ..
