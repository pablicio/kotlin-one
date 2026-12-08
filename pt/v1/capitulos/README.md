# Capítulos — Kotlin One

Uma pasta por capítulo, com os arquivos **inteiros** daquele ponto do
livro. O texto mostra muitos arquivos em pedaços; aqui eles compilam.

Dentro do contêiner do livro (veja o README da raiz):

```bash
cd capitulos/16-sealed
sh roda.sh
```

Cada `roda.sh` compila com o `kotlinc` da linha 2.4 e roda o que o
capítulo roda. Quando o capítulo mostra um erro de compilação de
propósito, a linha vem marcada com `# falha:` e o script segue em
frente, imprimindo a mensagem do compilador.

Os capítulos 1, 2 e 29 não têm programa novo: o 29 só lê o arquivo de
2023, que está em `29-o-modulo-1-9/consorcio/carta/`. As pastas 32 e
33 são o projeto completo, igual a `projeto-final/varzea`. Nas pastas
dos capítulos que ganharam trechos na edição ampliada, esses trechos
estão na subpasta `novos/`.

Tudo aqui foi executado com Kotlin 2.4.21 e Java 17.
