#!/bin/sh
# Kotlin One, capítulo 06-texto
# Rode dentro do contêiner do livro (veja o README).
K_HOME="${K:-/opt/kotlinc}"
set -e
kotlinc Cota.kt Compara.kt Pedacos.kt Modelo.kt Turco.kt -d classes
java -cp "classes:$K_HOME/lib/kotlin-stdlib.jar" CotaKt
java -cp "classes:$K_HOME/lib/kotlin-stdlib.jar" ComparaKt
java -cp "classes:$K_HOME/lib/kotlin-stdlib.jar" PedacosKt
java -cp "classes:$K_HOME/lib/kotlin-stdlib.jar" ModeloKt
java -cp "classes:$K_HOME/lib/kotlin-stdlib.jar" TurcoKt
