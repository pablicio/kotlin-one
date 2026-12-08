# Projeto final — kotlin-one

A pasta `varzea` como ela está na manhã de 15 de setembro de 2026
(capítulo 24): a carta que distingue saldo nulo de saldo zero, uma
página por cota e os quatro testes.

Kotlin da linha 2.4 e Java 17. Dentro do container do livro:

```bash
cd projeto-final/varzea
./roda.sh
```

O script compila o dublê do `SaldoCota`, compila todos os `.kt` numa
pasta `classes` e roda, em ordem: versão, testes de unidade, a conferência
da lista (capítulo 16, com sealed), páginas e teste das páginas.
Qualquer falha para a sequência.
