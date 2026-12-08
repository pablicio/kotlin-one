# Kotlin One

<p align="center">
  <a href="../README.md"><img src="https://img.shields.io/badge/PT-Português-6b7280?style=for-the-badge" alt="Português"></a>
  &nbsp;
  <a href="README.md"><img src="https://img.shields.io/badge/EN-English-1D4ED8?style=for-the-badge" alt="English"></a>
</p>

<p align="center">
  <a href="https://www.pensarbem.com.br/kotlin-one"><img src="../docs/covers/kotlin-one.png" alt="Kotlin One cover" width="180"></a>
</p>


Volume 1 teaches Kotlin with the letter that null cannot pretend is zero. Volume 2 takes the **Vale Fundo** app to the stores, with Compose Multiplatform.

<p align="center">
  [![Preview](https://img.shields.io/badge/Pensar_Bem-preview-009739?style=for-the-badge)](https://www.pensarbem.com.br/kotlin-one)
  [![Amazon](https://img.shields.io/badge/Amazon-buy-FF9900?style=for-the-badge)](https://www.amazon.com.br/dp/B0HSLGY4F5)
</p>

## The system the two volumes build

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


## How to follow the book

The e-book teaches; this folder lets the program run. Open `pt/v1`, build the image and start a shell. Each chapter has an examples folder — the file **as it stood at that point in the story**, not the finished system.

```bash
cd pt/v1
docker build -t book .
docker run --rm -it -v "${PWD}:/projeto" book bash
```

In PowerShell the volume is `"${PWD}:/projeto"`. The final project, when present, is the whole system at the last chapter — useful once you have built the pieces.


## How this book connects

- **[Kotlin One · volume 2](../pt/v2/)** — from day 15 to the stores, with Compose Multiplatform
- **[Dart One](../../dart-one/en/README.md)** — Flutter and Dart solve the same kind of product on another stack
- **[Swift One](../../swift-one/en/README.md)** — iPhone and the queue emptiness cannot crash
- **[Java One](../../java-one/en/README.md)** — the JVM Kotlin shares, seen from the server side

## License

Companion code is MIT (Thiago Nogueira / Editora Pensar Bem). Book text, covers and art belong to the publisher.

— [Editora Pensar Bem](https://www.pensarbem.com.br) · [technology catalog](https://www.pensarbem.com.br/tecnologia)
