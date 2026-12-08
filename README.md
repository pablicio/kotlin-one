# Kotlin One — código-fonte dos livros

<p align="center">
  <a href="README.md"><img src="https://img.shields.io/badge/PT-Português-009739?style=for-the-badge" alt="Português"></a>
  &nbsp;
  <a href="en/README.md"><img src="https://img.shields.io/badge/EN-English-6b7280?style=for-the-badge" alt="English"></a>
</p>


<p align="center">
  <a href="https://www.pensarbem.com.br/kotlin-one"><img src="docs/covers/kotlin-one.png" alt="Capa Kotlin One Do primeiro main à carta que o nulo não pode fingir ser zero" width="180"></a>
  <a href="https://www.pensarbem.com.br/kotlin-one-v2"><img src="https://pensarbem.b-cdn.net/public/livros/kotlin-one-v2.jpg" alt="Capa Kotlin One Volume 2 · Do dia 15 às lojas" width="180"></a>
</p>

**Do primeiro main à carta que o nulo não pode fingir ser zero — e do dia 15 às lojas.**

Acervo oficial de exemplos, Docker e projetos finais da série **Kotlin One**, da [Editora Pensar Bem](https://www.pensarbem.com.br/tecnologia). O e-book não entra neste repositório: aqui está o código que o livro constrói, capítulo a capítulo, para você rodar, quebrar e consertar.

<p align="center">
  [![Prévia e compra](https://img.shields.io/badge/Pensar_Bem-prévia_e_compra-009739?style=for-the-badge)](https://www.pensarbem.com.br/kotlin-one)
  [![Amazon](https://img.shields.io/badge/Amazon-comprar-FF9900?style=for-the-badge)](https://www.amazon.com.br/dp/B0HSLGY4F5)
</p>

<p align="center">
  [![Prévia e compra](https://img.shields.io/badge/Pensar_Bem-prévia_e_compra-009739?style=for-the-badge)](https://www.pensarbem.com.br/kotlin-one-v2)
</p>

## Por que este repositório existe

Cada livro da Pensar Bem ensina construindo um sistema de verdade. Este repositório é o laboratório: pastas por capítulo, a versão do arquivo naquele ponto da história, o Dockerfile com as versões fixadas e, quando o volume fecha um sistema, o projeto final.

Palavras que o leitor busca e que este acervo cobre: código-fonte Kotlin Android Compose Multiplatform app mobile.

## Volumes neste repositório

| Livro | Pasta | Página |
|---|---|---|
| [Kotlin One · Do primeiro main à carta que o nulo não pode fingir ser zero](pt/v1/) | [`pt/v1/`](pt/v1/) | [https://www.pensarbem.com.br/kotlin-one](https://www.pensarbem.com.br/kotlin-one) |
| [Kotlin One · Volume 2 · Do dia 15 às lojas](pt/v2/) | [`pt/v2/`](pt/v2/) | [https://www.pensarbem.com.br/kotlin-one-v2](https://www.pensarbem.com.br/kotlin-one-v2) |

## Como usar

1. Clone este repositório (ou baixe só o volume que está lendo).
2. Entre na pasta do volume, em português: `pt/v1`, `pt/v2`, …
3. Siga o `README.md` da pasta — o comando Docker está lá.
4. Abra a pasta `capitulos/` do capítulo que está lendo e rode o arquivo.

```bash
git clone <url-deste-repositorio> kotlin-one
cd kotlin-one/pt/v1
```

No PowerShell o volume do Docker é `"${PWD}:/projeto"`.

## O livro, não o zip

O PDF e o EPUB — com a história, os erros comentados e a prévia grátis — ficam em [pensarbem.com.br/tecnologia](https://www.pensarbem.com.br/tecnologia). Este código é o acompanhamento. Se um arquivo aparece em mais de um capítulo, a pasta de cada capítulo guarda a versão daquele ponto do livro.

### Kotlin One — Do primeiro main à carta que o nulo não pode fingir ser zero

Kotlin do zero até a carta que o presidente lê em voz alta. Tipos, funções, nulo explícito, a cota, a lista da assembleia e o arquivo novo ao lado de um jar em Java 17 que está no ar desde 2014. Um projeto só, o Consórcio Vale Fundo: saldo nulo e saldo zero não podem dizer a mesma frase.

Código em [`pt/v1/`](pt/v1/). Livro: [https://www.pensarbem.com.br/kotlin-one](https://www.pensarbem.com.br/kotlin-one).
### Kotlin One — Volume 2 · Do dia 15 às lojas

Depois da assembleia de 15 de setembro, a carta que distingue saldo nulo de saldo zero sai do papel e vai para o celular. Kotlin Multiplatform e Compose Multiplatform, tela a tela, com prints reais: o app Vale Fundo no Android e no iPhone, as regras escritas uma vez, e a publicação no Google Play e na App Store, passo a passo.

Código em [`pt/v2/`](pt/v2/). Livro: [https://www.pensarbem.com.br/kotlin-one-v2](https://www.pensarbem.com.br/kotlin-one-v2).


## Idiomas

- **Português:** código em `pt/`, documentação neste README.
- **English:** [en/README.md](en/README.md). Quando a edição em inglês tem nomes de arquivo próprios, o código fica em `en/v1`, `en/v2`, …

## Licença

O código deste acervo está sob a licença MIT (Thiago Nogueira / Editora Pensar Bem). O texto, as capas e as artes dos livros são da editora e não entram neste repositório.

— [Editora Pensar Bem](https://www.pensarbem.com.br) · [catálogo de tecnologia](https://www.pensarbem.com.br/tecnologia)
