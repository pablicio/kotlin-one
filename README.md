# Kotlin One

<p align="center">
  <a href="README.md"><img src="https://img.shields.io/badge/PT-Português-009739?style=for-the-badge" alt="Português"></a>
  &nbsp;
  <a href="en/README.md"><img src="https://img.shields.io/badge/EN-English-6b7280?style=for-the-badge" alt="English"></a>
</p>

<p align="center">
  <a href="https://www.pensarbem.com.br/kotlin-one"><img src="docs/covers/kotlin-one.png" alt="Capa Kotlin One" width="180"></a>
</p>


O volume 1 ensina Kotlin na carta que o nulo não pode fingir ser zero. O volume 2 leva o app **Vale Fundo** às lojas, com Compose Multiplatform.

<p align="center">
  [![Prévia e compra](https://img.shields.io/badge/Pensar_Bem-prévia_e_compra-009739?style=for-the-badge)](https://www.pensarbem.com.br/kotlin-one)
  [![Amazon](https://img.shields.io/badge/Amazon-comprar-FF9900?style=for-the-badge)](https://www.amazon.com.br/dp/B0HSLGY4F5)
</p>

## O sistema que os dois volumes constroem

```mermaid
flowchart TB
  subgraph v1 [Volume 1]
    MAIN[main] --> CARTA[A carta]
    CARTA --> NULL[null não finge ser zero]
  end
  subgraph v2 [Volume 2 · Vale Fundo]
    CMP[Compose Multiplatform] --> APP[App]
    APP --> LOJAS[Lojas]
  end
  v1 --> v2
```


## Como acompanhar o livro

O e-book ensina; esta pasta deixa o programa rodando. Entre em `pt/v1`, construa a imagem e abra um terminal nela. Cada capítulo do livro tem uma pasta de exemplos — a versão do arquivo **naquele ponto da história**, não a versão final.

```bash
cd pt/v1
docker build -t livro .
docker run --rm -it -v "${PWD}:/projeto" livro bash
```

No PowerShell o volume é `"${PWD}:/projeto"`. O projeto final, quando existe, é o sistema inteiro no estado do último capítulo — útil para ver o desenho completo depois de ter construído as peças.


## Com quem este livro conversa

- **[Kotlin One · volume 2](pt/v2/)** — do dia 15 às lojas, com Compose Multiplatform
- **[Dart One](../dart-one/)** — Flutter e Dart resolvem o mesmo tipo de produto, com outra pilha
- **[Swift One](../swift-one/)** — iPhone e a fila que o vazio não pode derrubar
- **[Java One](../java-one/)** — a JVM que o Kotlin compartilha, vista pelo lado do servidor

## Licença

O código é MIT (Thiago Nogueira / Editora Pensar Bem). O texto, as capas e as artes dos livros são da editora.

— [Editora Pensar Bem](https://www.pensarbem.com.br) · [catálogo de tecnologia](https://www.pensarbem.com.br/tecnologia)
