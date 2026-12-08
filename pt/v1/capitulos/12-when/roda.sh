#!/bin/sh
# Kotlin One, capítulo 12-when
# Rode dentro do contêiner do livro (veja o README).
K_HOME="${K:-/opt/kotlinc}"
set -e
kotlinc Status.kt Cota.kt Situacao.kt Frase.kt Main.kt -include-runtime -d when.jar
java -cp when.jar MainKt
# falha: SUSPENSA entrou no enum e o when não sabe falar dela
kotlinc faltando/Status.kt faltando/Situacao.kt -d x.jar || echo "(erro esperado: o capítulo mostra esta falha)"
# trechos da edição ampliada
cd novos
kotlinc Enum.kt -d classes
# falha: o valueOf recusa "suspensa" em minúsculas
java -cp "classes:$K_HOME/lib/kotlin-stdlib.jar" EnumKt || echo "(erro esperado: o capítulo mostra esta falha)"
cd ..
