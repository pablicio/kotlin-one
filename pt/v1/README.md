# Kotlin One — Do primeiro main à carta que o nulo não pode fingir ser zero

<p align="center">
  <a href="../../README.md"><img src="https://img.shields.io/badge/PT-Português-009739?style=for-the-badge" alt="Português"></a>
  &nbsp;
  <a href="../../en/README.md"><img src="https://img.shields.io/badge/EN-English-6b7280?style=for-the-badge" alt="English"></a>
</p>


<p align="center">
  <a href="https://www.pensarbem.com.br/kotlin-one">
    <img src="../../docs/covers/kotlin-one.png" alt="Capa do livro Kotlin One Do primeiro main à carta que o nulo não pode fingir ser zero, Editora Pensar Bem" width="260">
  </a>
</p>


<p align="center">
  [![Prévia e compra](https://img.shields.io/badge/Pensar_Bem-prévia_e_compra-009739?style=for-the-badge)](https://www.pensarbem.com.br/kotlin-one)
  [![Amazon](https://img.shields.io/badge/Amazon-comprar-FF9900?style=for-the-badge)](https://www.amazon.com.br/dp/B0HSLGY4F5)
</p>

Código-fonte oficial para acompanhar o livro **Kotlin One: Do primeiro main à carta que o nulo não pode fingir ser zero**. Exemplos por capítulo, ambiente Docker e o projeto que o livro constrói. O e-book (PDF/EPUB) fica em [https://www.pensarbem.com.br/kotlin-one](https://www.pensarbem.com.br/kotlin-one).

Kotlin do zero até a carta que o presidente lê em voz alta. Tipos, funções, nulo explícito, a cota, a lista da assembleia e o arquivo novo ao lado de um jar em Java 17 que está no ar desde 2014. Um projeto só, o Consórcio Vale Fundo: saldo nulo e saldo zero não podem dizer a mesma frase.

## Como executar

Abra esta pasta no terminal. Com o Docker instalado e aberto:

```bash
docker build -t kotlin-one .
docker run --rm -it -v "${PWD}:/projeto" kotlin-one bash
```

No PowerShell o volume é `"${PWD}:/projeto"`.

Cada capítulo do livro tem uma pasta em `capitulos/` (ou o equivalente deste volume). Entre na pasta do capítulo que está lendo e rode o arquivo. O primeiro é:

`capitulos/ (236 arquivos)`

## O que tem neste volume

- `capitulos/` — um arquivo por exemplo, na ordem do livro
- `Dockerfile` — versões fixadas para repetir a saída da página
- projeto final, quando o volume fecha um sistema (`projeto-final/`, `projeto/` ou equivalente)

### Arquivos por capítulo

Os exemplos deste volume estão nas pastas de projeto listadas acima.


Se um arquivo aparece em mais de um capítulo, a pasta de cada capítulo guarda a versão daquele ponto do livro.

## Comprar o livro

- Página e prévia: [https://www.pensarbem.com.br/kotlin-one](https://www.pensarbem.com.br/kotlin-one)
- Catálogo de tecnologia: [https://www.pensarbem.com.br/tecnologia](https://www.pensarbem.com.br/tecnologia)
- Amazon: [https://www.amazon.com.br/dp/B0HSLGY4F5](https://www.amazon.com.br/dp/B0HSLGY4F5)

Série completa: [README da série](../../README.md).

Fonte: Editora Pensar Bem · https://www.pensarbem.com.br
