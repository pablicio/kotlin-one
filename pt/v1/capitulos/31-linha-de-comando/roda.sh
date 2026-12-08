#!/bin/sh
# Kotlin One, capítulo 31-linha-de-comando
# Rode dentro do contêiner do livro (veja o README).
K_HOME="${K:-/opt/kotlinc}"
set -e
kotlinc Argumentos.kt -d classes
java -cp "classes:$K_HOME/lib/kotlin-stdlib.jar" ArgumentosKt
java -cp "classes:$K_HOME/lib/kotlin-stdlib.jar" ArgumentosKt assembleia.csv "assembleia de setembro.csv" 15
javap -cp classes ArgumentosKt
