#!/bin/sh
# Kotlin One, capítulo 29-o-modulo-1-9
# Rode dentro do contêiner do livro (veja o README).
K_HOME="${K:-/opt/kotlinc}"
set -e
# Este capítulo só lê o arquivo de 2023 (consorcio/carta/CartaContemplada.kt).
# Não há o que compilar: o módulo 1.9 fica onde está.
cat consorcio/carta/CartaContemplada.kt
