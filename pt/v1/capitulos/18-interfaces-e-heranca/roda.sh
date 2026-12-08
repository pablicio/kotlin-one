#!/bin/sh
# Kotlin One, capítulo 18-interfaces-e-heranca
# Rode dentro do contêiner do livro (veja o README).
K_HOME="${K:-/opt/kotlinc}"
set -e
kotlinc Saidas.kt -d classes && java -cp "classes:$K_HOME/lib/kotlin-stdlib.jar" SaidasKt
kotlinc Heranca.kt -d heranca && java -cp "heranca:$K_HOME/lib/kotlin-stdlib.jar" HerancaKt
# falha: a classe não cumpre o contrato da interface
kotlinc Faltou.kt -d x || echo "(erro esperado: o capítulo mostra esta falha)"
# falha: falta override
kotlinc SemOverride.kt -d x || echo "(erro esperado: o capítulo mostra esta falha)"
# falha: a classe-mãe não é open
kotlinc Final.kt -d x || echo "(erro esperado: o capítulo mostra esta falha)"
