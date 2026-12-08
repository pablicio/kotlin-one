#!/bin/sh
# Kotlin One, capítulo 00-antes-de-comecar
# Rode dentro do contêiner do livro (veja o README).
K_HOME="${K:-/opt/kotlinc}"
set -e
kotlinc Assembleia.kt -include-runtime -d assembleia.jar
java -jar assembleia.jar
