#!/bin/sh
# Abre a bancada do livro na pasta atual
docker run -it --rm \
  -v "$PWD":/projeto \
  -v gradle-cache:/root/.gradle \
  valefundo-bancada bash
