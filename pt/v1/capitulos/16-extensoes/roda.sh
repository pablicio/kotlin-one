#!/bin/sh
# Kotlin One, capítulo 16-extensoes
# Rode dentro do contêiner do livro (veja o README).
K_HOME="${K:-/opt/kotlinc}"
set -e
kotlinc Reais.kt Frase.kt Main.kt -include-runtime -d reais.jar && java -cp reais.jar MainKt
kotlinc Reais.kt -d reais
javap -cp reais ReaisKt
javac -cp reais -d reais Usa.java
java -cp "reais:$K_HOME/lib/kotlin-stdlib.jar" Usa
# trechos da edição ampliada
cd novos
kotlinc Membro.kt -d membro && java -cp "membro:$K_HOME/lib/kotlin-stdlib.jar" MembroKt
kotlinc Sombra.kt -d sombra && java -cp "sombra:$K_HOME/lib/kotlin-stdlib.jar" SombraKt
cd ..
