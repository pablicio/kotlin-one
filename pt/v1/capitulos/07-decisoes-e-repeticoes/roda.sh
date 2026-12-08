#!/bin/sh
# Kotlin One, capítulo 07-decisoes-e-repeticoes
# Rode dentro do contêiner do livro (veja o README).
K_HOME="${K:-/opt/kotlinc}"
set -e
kotlinc Faixa.kt Expressao.kt Parcelas.kt Intervalos.kt -d classes
java -cp "classes:$K_HOME/lib/kotlin-stdlib.jar" FaixaKt
java -cp "classes:$K_HOME/lib/kotlin-stdlib.jar" ExpressaoKt
java -cp "classes:$K_HOME/lib/kotlin-stdlib.jar" ParcelasKt
java -cp "classes:$K_HOME/lib/kotlin-stdlib.jar" IntervalosKt
# falha: o if usado como valor precisa de else
kotlinc SemElse.kt -d x || echo "(erro esperado: o capítulo mostra esta falha)"
