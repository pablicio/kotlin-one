#!/bin/sh
# Kotlin One, capítulo 05-val-var-e-tipo
# Rode dentro do contêiner do livro (veja o README).
K_HOME="${K:-/opt/kotlinc}"
set -e
kotlinc Saldo.kt -include-runtime -d saldo.jar && java -jar saldo.jar
kotlinc Soma.kt -include-runtime -d soma.jar && java -jar soma.jar
kotlinc Limite.kt -include-runtime -d limite.jar && java -jar limite.jar
# falha: o capítulo mostra o type mismatch
kotlinc Misturado.kt -d misturado.jar || echo "(erro esperado: o capítulo mostra esta falha)"
# trechos da edição ampliada
cd novos
kotlinc Parcelas.kt Ponto.kt -d classes
java -cp "classes:$K_HOME/lib/kotlin-stdlib.jar" ParcelasKt
# falha: o toInt() recusa o ponto de milhar
java -cp "classes:$K_HOME/lib/kotlin-stdlib.jar" PontoKt || echo "(erro esperado: o capítulo mostra esta falha)"
cd ..
