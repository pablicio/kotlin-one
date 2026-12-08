#!/bin/sh
# Abre o app numa tela invisível e salva um print.
# Uso: sh print.sh tela.png
SAIDA=${1:-tela.png}
Xvfb :9 -screen 0 1300x2700x24 >/dev/null 2>&1 &
export DISPLAY=:9
export SKIKO_RENDER_API=SOFTWARE
./gradlew -q :shared:run -Pprincipal=valefundo.PrintMainKt &
until xdotool search --onlyvisible --name "Vale Fundo" \
    >/dev/null 2>&1; do
  sleep 2
done
JANELA=$(xdotool search --onlyvisible --name "Vale Fundo")
xdotool windowmove "$JANELA" 0 0
xdotool mousemove 1290 2690
sleep 5
import -window root -crop 1200x2580+0+0 +repage "$SAIDA"
pkill -x java
pkill -x Xvfb
echo "print salvo em $SAIDA"
