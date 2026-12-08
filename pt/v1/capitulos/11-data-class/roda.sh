#!/bin/sh
# Kotlin One, capítulo 11-data-class
# Rode dentro do contêiner do livro (veja o README).
K_HOME="${K:-/opt/kotlinc}"
set -e
kotlinc Iguais.kt -include-runtime -d iguais.jar && java -jar iguais.jar
kotlinc Desmonta.kt -include-runtime -d desmonta.jar && java -jar desmonta.jar
# trechos da edição ampliada
cd novos
kotlinc Identico.kt -d classes
# falha: o copy passa pelo init, que recusa 457-A
java -cp "classes:$K_HOME/lib/kotlin-stdlib.jar" IdenticoKt || echo "(erro esperado: o capítulo mostra esta falha)"
# falha: data class sem propriedade
kotlinc Vazia.kt -d x || echo "(erro esperado: o capítulo mostra esta falha)"
# falha: parâmetro sem val numa data class
kotlinc Param.kt -d x || echo "(erro esperado: o capítulo mostra esta falha)"
cd ..
