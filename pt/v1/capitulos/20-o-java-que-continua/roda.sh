#!/bin/sh
# Kotlin One, capítulo 20-o-java-que-continua
# Rode dentro do contêiner do livro (veja o README).
K_HOME="${K:-/opt/kotlinc}"
set -e
mkdir -p dubles-out
javac -d dubles-out dubles/consorcio/saldo/SaldoCota.java
kotlinc -cp dubles-out Reais.kt Frase.kt Consulta.kt -include-runtime -d consulta.jar
java -cp "consulta.jar:dubles-out" ConsultaKt
# compila, e para rodando: o Java devolveu null para um Int
kotlinc -cp dubles-out Otavio.kt -include-runtime -d otavio.jar
java -cp "otavio.jar:dubles-out" OtavioKt || true
# trechos da edição ampliada
cd novos
kotlinc Getters.kt -d classes && java -cp "classes:$K_HOME/lib/kotlin-stdlib.jar" GettersKt
cd ..
