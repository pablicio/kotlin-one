#!/bin/sh
# Kotlin One, capítulo 24-testes
# Rode dentro do contêiner do livro (veja o README).
K_HOME="${K:-/opt/kotlinc}"
set -e
kotlinc *.kt -cp $K_HOME/lib/kotlin-test.jar -include-runtime -d testes.jar
CP="testes.jar:$K_HOME/lib/kotlin-test.jar"
java -cp "$CP" TesteFraseKt
java -cp "$CP" TesteLeituraKt
java -cp "$CP" TesteNomesKt
# trechos da edição ampliada
cd novos
kotlinc Base.kt TesteConferencia.kt -cp $K_HOME/lib/kotlin-test.jar -d classes
# falha: o assertTrue final pega a lista vazia
java -cp "classes:$K_HOME/lib/kotlin-stdlib.jar:$K_HOME/lib/kotlin-test.jar" TesteConferenciaKt || echo "(erro esperado: o capítulo mostra esta falha)"
cd ..
