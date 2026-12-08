#!/bin/sh
# A manhã do dia 15 (capítulo 24), na ordem do LEIA-ME.
set -e
K=${K:-/opt/kotlinc}
CP="classes:dubles-out:$K/lib/kotlin-test.jar"
javac -d dubles-out dubles/consorcio/saldo/SaldoCota.java
kotlinc *.kt -cp "dubles-out:$K/lib/kotlin-test.jar" -d classes
for m in VersaoKt TesteFraseKt TesteLeituraKt TesteCartaKt \
         ConferenciaKt PaginasKt TestePaginasKt; do
    kotlin -cp "$CP" "$m"
done
