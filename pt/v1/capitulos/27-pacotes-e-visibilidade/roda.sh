#!/bin/sh
# Kotlin One, capítulo 27-pacotes-e-visibilidade
# Rode dentro do contêiner do livro (veja o README).
K_HOME="${K:-/opt/kotlinc}"
set -e
# falha: duas funções ultima no mesmo pacote
kotlinc conflito/TesteCarta.kt conflito/TesteLeitura.kt -d x || echo "(erro esperado: o capítulo mostra esta falha)"
kotlinc privado/TesteCarta.kt privado/TesteLeitura.kt -d classes
java -cp "classes:$K_HOME/lib/kotlin-stdlib.jar" TesteCartaKt
java -cp "classes:$K_HOME/lib/kotlin-stdlib.jar" TesteLeituraKt
javac -d out dubles/consorcio/saldo/SaldoCota.java
kotlinc ensaio/Frase.kt ensaio/Usa.kt -cp out -d pacote
find pacote -name '*.class'
java -cp "pacote:out:$K_HOME/lib/kotlin-stdlib.jar" UsaKt
# falha: saldo é private na Cota2
kotlinc ensaio/Privado.kt -d x || echo "(erro esperado: o capítulo mostra esta falha)"
