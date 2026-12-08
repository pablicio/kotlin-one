#!/bin/sh
# Abre o app numa tela invisível e salva um print.
# Uso: sh print.sh tela.png
# LARGURA e ALTURA mudam o tamanho, em pixels.
SAIDA=${1:-tela.png}
L=${LARGURA:-1200}
A=${ALTURA:-2580}
Xvfb :9 -screen 0 $((L + 100))x$((A + 120))x24 >/dev/null 2>&1 &
export DISPLAY=:9
export SKIKO_RENDER_API=SOFTWARE
./gradlew -q :shared:run -Pprincipal=valefundo.PrintMainKt &
until xdotool search --onlyvisible --name "Vale Fundo" \
    >/dev/null 2>&1; do
  sleep 2
done
JANELA=$(xdotool search --onlyvisible --name "Vale Fundo")
xdotool windowmove "$JANELA" 0 0
xdotool mousemove $((L + 90)) $((A + 110))
sleep 5
import -window root -crop ${L}x${A}+0+0 +repage "$SAIDA"
pkill -x java
pkill -x Xvfb
echo "print salvo em $SAIDA"
