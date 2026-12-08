#!/bin/sh
# Kotlin One, capítulo 22-excecoes
# Rode dentro do contêiner do livro (veja o README).
K_HOME="${K:-/opt/kotlinc}"
set -e
kotlinc Status.kt Cota.kt Situacao.kt Reais.kt Frase.kt Leitura.kt Carta.kt Exercicio.kt -include-runtime -d carta.jar
java -cp carta.jar CartaKt
java -cp carta.jar ExercicioKt
mv assembleia.csv assembleia.bak && java -cp carta.jar CartaKt; mv assembleia.bak assembleia.csv
# trechos da edição ampliada
cd novos
kotlinc Leitura.kt Carta.kt Abrir.kt -d classes
java -cp "classes:$K_HOME/lib/kotlin-stdlib.jar" CartaKt
# falha: a segunda chamada de abrir lança ArquivoAusente
java -cp "classes:$K_HOME/lib/kotlin-stdlib.jar" AbrirKt || echo "(erro esperado: o capítulo mostra esta falha)"
cp estragado.csv assembleia.csv
# falha: saldo inválido: '86.400', com a pilha de chamadas
java -cp "classes:$K_HOME/lib/kotlin-stdlib.jar" CartaKt || echo "(erro esperado: o capítulo mostra esta falha)"
cd ..
