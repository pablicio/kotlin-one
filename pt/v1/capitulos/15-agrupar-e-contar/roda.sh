#!/bin/sh
# Kotlin One, capítulo 15-agrupar-e-contar
# Rode dentro do contêiner do livro (veja o README).
K_HOME="${K:-/opt/kotlinc}"
set -e
kotlinc Quadro.kt -d classes
# falha: o first { } final não acha 9999-Z
java -cp "classes:$K_HOME/lib/kotlin-stdlib.jar" QuadroKt || echo "(erro esperado: o capítulo mostra esta falha)"
