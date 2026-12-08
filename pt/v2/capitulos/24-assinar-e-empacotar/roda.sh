#!/bin/sh
# Kotlin One volume 2, 24-assinar-e-empacotar
# Projeto no estado do fim do capítulo. Rode dentro da bancada.
RAIZ=$(cd "$(dirname "$0")" && pwd)
set -e
cd "$RAIZ/valefundo"
./gradlew :shared:allTests :androidApp:assembleDebug :shared:compileKotlinIosArm64
# chave de teste, só para conferir o pacote de publicação
CHAVE=/tmp/valefundo-teste.jks
[ -f $CHAVE ] || keytool -genkeypair -keystore $CHAVE -alias envio -keyalg RSA -keysize 2048 -validity 10000 -storepass teste123 -keypass teste123 -dname "CN=Teste, O=Teste, C=BR"
VALEFUNDO_CHAVE=$CHAVE VALEFUNDO_SENHA=teste123 ./gradlew :androidApp:bundleRelease
