#!/bin/sh
# Kotlin One, capítulo 19-genericos
# Rode dentro do contêiner do livro (veja o README).
K_HOME="${K:-/opt/kotlinc}"
set -e
kotlinc Genericos.kt -d classes && java -cp "classes:$K_HOME/lib/kotlin-stdlib.jar" GenericosKt
kotlinc Maior.kt -d maior && java -cp "maior:$K_HOME/lib/kotlin-stdlib.jar" MaiorKt
# falha: Cota não é Comparable
kotlinc Limite.kt -d x || echo "(erro esperado: o capítulo mostra esta falha)"
# falha: a JVM apaga o List<String>
kotlinc Apagado.kt -d x || echo "(erro esperado: o capítulo mostra esta falha)"
# falha: MutableList<Cota> não passa por MutableList<Any>
kotlinc Variancia.kt -d x || echo "(erro esperado: o capítulo mostra esta falha)"
