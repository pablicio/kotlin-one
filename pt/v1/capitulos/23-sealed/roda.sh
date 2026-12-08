#!/bin/sh
# Kotlin One, capítulo 23-sealed
# Rode dentro do contêiner do livro (veja o README).
K_HOME="${K:-/opt/kotlinc}"
set -e
kotlinc Status.kt Conferencia.kt -include-runtime -d conferencia.jar
java -cp conferencia.jar ConferenciaKt
# falha: o caso EmDisputa ainda não tem ramo no when
(cd quarta && kotlinc Quarta.kt -d q.jar) || echo "(erro esperado: o capítulo mostra esta falha)"
