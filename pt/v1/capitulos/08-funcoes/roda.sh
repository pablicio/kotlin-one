#!/bin/sh
# Kotlin One, capítulo 08-funcoes
# Rode dentro do contêiner do livro (veja o README).
K_HOME="${K:-/opt/kotlinc}"
set -e
kotlinc Frase.kt -include-runtime -d frase.jar && java -jar frase.jar
kotlinc Frase.kt Carta.kt -include-runtime -d carta.jar && java -cp carta.jar CartaKt
kotlinc Frase.kt Linha.kt -include-runtime -d linha.jar && java -cp linha.jar LinhaKt
# trechos da edição ampliada
cd novos
kotlinc Faixa.kt -d classes && java -cp "classes:$K_HOME/lib/kotlin-stdlib.jar" FaixaKt
kotlinc Aviso.kt -d aviso && java -cp "aviso:$K_HOME/lib/kotlin-stdlib.jar" AvisoKt
# falha: o val de dentro da função não existe fora dela
kotlinc Escopo.kt -d x || echo "(erro esperado: o capítulo mostra esta falha)"
# falha: um caminho da função termina sem return
kotlinc Retorno.kt -d x || echo "(erro esperado: o capítulo mostra esta falha)"
cd ..
