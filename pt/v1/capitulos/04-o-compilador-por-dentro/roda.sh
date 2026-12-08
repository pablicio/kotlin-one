#!/bin/sh
# Kotlin One, capítulo 04-o-compilador-por-dentro
# Rode dentro do contêiner do livro (veja o README).
K_HOME="${K:-/opt/kotlinc}"
set -e
kotlinc Ola.kt -include-runtime -d ola.jar && java -jar ola.jar
kotlinc Ola.kt -d sem.jar && java -jar sem.jar
kotlinc Lista.kt -d lista.jar
# falha: sem a biblioteca padrão, o listOf não acha CollectionsKt
java -jar lista.jar || echo "(erro esperado: o capítulo mostra esta falha)"
kotlinc Ola.kt Lurdes.kt Lista.kt Taxa.kt -d classes
java -cp "classes:$K_HOME/lib/kotlin-stdlib.jar" LurdesKt
java -cp "classes:$K_HOME/lib/kotlin-stdlib.jar" ListaKt
javap -c -cp classes TaxaKt
