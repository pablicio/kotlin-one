#!/bin/sh
# Kotlin One, capítulo 09-nulo
# Rode dentro do contêiner do livro (veja o README).
K_HOME="${K:-/opt/kotlinc}"
set -e
kotlinc Fevereiro.kt -include-runtime -d fev.jar && java -jar fev.jar
kotlinc Nulo.kt -include-runtime -d nulo.jar && java -jar nulo.jar
# falha: Int não aceita null
kotlinc SemInterrogacao.kt -d x.jar || echo "(erro esperado: o capítulo mostra esta falha)"
# o programa compila e para rodando, com NullPointerException
kotlinc Exclama.kt -include-runtime -d exclama.jar && java -jar exclama.jar || true
# trechos da edição ampliada
cd novos
kotlinc Conversao.kt -d classes && java -cp "classes:$K_HOME/lib/kotlin-stdlib.jar" ConversaoKt
# falha: comparar um Int? com > não compila
kotlinc Curto.kt -d x || echo "(erro esperado: o capítulo mostra esta falha)"
cd ..
