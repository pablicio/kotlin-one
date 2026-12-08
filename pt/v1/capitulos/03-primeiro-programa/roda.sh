#!/bin/sh
# Kotlin One, capítulo 03-primeiro-programa
# Rode dentro do contêiner do livro (veja o README).
K_HOME="${K:-/opt/kotlinc}"
set -e
kotlinc Ola.kt -include-runtime -d ola.jar
java -jar ola.jar
jar tf ola.jar | grep '^Ola'
javap -cp ola.jar OlaKt
