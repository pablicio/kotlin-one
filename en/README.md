# Kotlin One

<p align="center">
  <a href="../README.md"><img src="https://img.shields.io/badge/PT-Português-6b7280?style=for-the-badge" alt="Português"></a>
  &nbsp;
  <a href="README.md"><img src="https://img.shields.io/badge/EN-English-1D4ED8?style=for-the-badge" alt="English"></a>
</p>


<p align="center">
  <a href="../pt/v1/"><img src="https://img.shields.io/badge/v1-Language-009739?style=for-the-badge" alt="Volume 1 · The letter"></a>
  <a href="../pt/v2/"><img src="https://img.shields.io/badge/v2-Vale_Fundo-009739?style=for-the-badge" alt="Volume 2 · Vale Fundo"></a>
</p>
<p align="center">
  <a href="https://www.pensarbem.com.br/kotlin-one"><img src="../docs/covers/kotlin-one.png" alt="Kotlin One cover" width="180"></a>
</p>


Volume 1 teaches Kotlin with the letter that null cannot pretend is zero. Volume 2 takes the **Vale Fundo** app to the stores, with Compose Multiplatform.

| Volume | Code | Book |
|---|---|---|
| **1 · The letter** | [open](../pt/v1/) | [preview](https://www.pensarbem.com.br/kotlin-one) · [Amazon](https://www.amazon.com.br/dp/B0HSLGY4F5) |
| **2 · Vale Fundo** | [open](../pt/v2/) | [preview](https://www.pensarbem.com.br/kotlin-one-v2) |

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


## Run this

The book is at pensarbem.com.br. This folder is the lab: code from each page, in chapter order. Open `pt/v1`, build the image, start a shell.

```bash
cd pt/v1
docker build -t book .
docker run --rm -it -v "${PWD}:/projeto" book bash
```

In PowerShell the volume is `"${PWD}:/projeto"`. If `projeto-final/` (or `projeto/`) is there, that is the system at the last chapter.


## How this book connects

- **[Kotlin One · volume 2](../pt/v2/)** — from day 15 to the stores, with Compose Multiplatform
- **[Dart One](../../dart-one/en/README.md)** — Flutter and Dart solve the same kind of product on another stack
- **[Swift One](../../swift-one/en/README.md)** — iPhone and the queue emptiness cannot crash
- **[Java One](../../java-one/en/README.md)** — the JVM Kotlin shares, seen from the server side

## License

Companion code is MIT (Thiago Nogueira / Editora Pensar Bem). Book text, covers and art belong to the publisher.

— [Editora Pensar Bem](https://www.pensarbem.com.br) · [technology catalog](https://www.pensarbem.com.br/tecnologia)
