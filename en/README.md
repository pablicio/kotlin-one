# Kotlin One — companion source code

<p align="center">
  <a href="../README.md"><img src="https://img.shields.io/badge/PT-Português-6b7280?style=for-the-badge" alt="Português"></a>
  &nbsp;
  <a href="README.md"><img src="https://img.shields.io/badge/EN-English-1D4ED8?style=for-the-badge" alt="English"></a>
</p>


<p align="center">
  <a href="https://www.pensarbem.com.br/kotlin-one"><img src="../docs/covers/kotlin-one-en.png" alt="Cover Kotlin One Do primeiro main à carta que o nulo não pode fingir ser zero" width="180"></a>
  <a href="https://www.pensarbem.com.br/kotlin-one-v2"><img src="https://pensarbem.b-cdn.net/public/livros/kotlin-one-v2.jpg" alt="Cover Kotlin One Volume 2 · Do dia 15 às lojas" width="180"></a>
</p>

**From the first main to the letter that null cannot pretend is zero — then from day 15 to the stores.**

Official examples, Docker images and final projects for the **Kotlin One** series from [Editora Pensar Bem](https://www.pensarbem.com.br/tecnologia). The e-book is not in this repository. What you get here is the code the book builds, chapter by chapter, so you can run it, break it and fix it.

<p align="center">
  [![Preview and buy](https://img.shields.io/badge/Pensar_Bem-preview-009739?style=for-the-badge)](https://www.pensarbem.com.br/kotlin-one)
  [![Amazon](https://img.shields.io/badge/Amazon-buy-FF9900?style=for-the-badge)](https://www.amazon.com.br/dp/B0HSLGY4F5)
  [![Portuguese edition](https://img.shields.io/badge/Edição-português-009739?style=for-the-badge)](https://www.pensarbem.com.br/kotlin-one)
</p>
<p align="center">
  [![Preview and buy](https://img.shields.io/badge/Pensar_Bem-preview-009739?style=for-the-badge)](https://www.pensarbem.com.br/kotlin-one-v2)
  [![Portuguese edition](https://img.shields.io/badge/Edição-português-009739?style=for-the-badge)](https://www.pensarbem.com.br/kotlin-one-v2)
</p>

## Why this repository exists

Every Pensar Bem programming book teaches by building a real system. This repository is the lab bench: one folder per chapter, the file as it stood at that point in the story, a Dockerfile with pinned versions, and a final project when the volume ships a full system.

Search terms this archive is built to answer: source code Kotlin Android Compose Multiplatform mobile app.

## Volumes in this repository

| Book | Folder | Page |
|---|---|---|
| Kotlin One · Do primeiro main à carta que o nulo não pode fingir ser zero | [../pt/v1/](../pt/v1/) | [https://www.pensarbem.com.br/kotlin-one](https://www.pensarbem.com.br/kotlin-one) |
| Kotlin One · Volume 2 · Do dia 15 às lojas | [../pt/v2/](../pt/v2/) | [https://www.pensarbem.com.br/kotlin-one-v2](https://www.pensarbem.com.br/kotlin-one-v2) |

## How to run it

1. Clone this repository.
2. Open the volume folder. English trees live under `en/v1` when the English edition has its own filenames; otherwise use `pt/v1` (chapter slugs match the Portuguese edition, which the English book also uses).
3. Follow that folder's README for the Docker command.

```bash
git clone <this-repo-url> kotlin-one
cd kotlin-one/pt/v1
```

In PowerShell the Docker volume is `"${PWD}:/projeto"`.

## The book, not the zip

PDF and EPUB — story, commented failures and a free preview — live at [pensarbem.com.br/tecnologia](https://www.pensarbem.com.br/tecnologia). If a file appears in more than one chapter, each chapter folder keeps the version from that point in the book.

### Kotlin One — Do primeiro main à carta que o nulo não pode fingir ser zero

Kotlin do zero até a carta que o presidente lê em voz alta. Tipos, funções, nulo explícito, a cota, a lista da assembleia e o arquivo novo ao lado de um jar em Java 17 que está no ar desde 2014. Um projeto só, o Consórcio Vale Fundo: saldo nulo e saldo zero não podem dizer a mesma frase.

Code: `pt/v1/` (Portuguese filenames, same programs). Book: [https://www.pensarbem.com.br/kotlin-one](https://www.pensarbem.com.br/kotlin-one).
### Kotlin One — Volume 2 · Do dia 15 às lojas

Depois da assembleia de 15 de setembro, a carta que distingue saldo nulo de saldo zero sai do papel e vai para o celular. Kotlin Multiplatform e Compose Multiplatform, tela a tela, com prints reais: o app Vale Fundo no Android e no iPhone, as regras escritas uma vez, e a publicação no Google Play e na App Store, passo a passo.

Code: `pt/v2/` (Portuguese filenames, same programs). Book: [https://www.pensarbem.com.br/kotlin-one-v2](https://www.pensarbem.com.br/kotlin-one-v2).


## Languages

- **Português:** [../README.md](../README.md) and code under `pt/`.
- **English:** this page. English-named sources, when they exist, live under `en/`.

## License

Companion code is MIT (Thiago Nogueira / Editora Pensar Bem). Book text, covers and art belong to the publisher and are not in this repository.

— [Editora Pensar Bem](https://www.pensarbem.com.br) · [technology catalog](https://www.pensarbem.com.br/tecnologia)
