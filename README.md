# Kotlin One

<p align="center">
  <a href="README.md"><img src="https://img.shields.io/badge/PT-Português-009739?style=for-the-badge" alt="Português"></a>
  &nbsp;
  <a href="en/README.md"><img src="https://img.shields.io/badge/EN-English-6b7280?style=for-the-badge" alt="English"></a>
</p>


<p align="center">
  <a href="pt/v1/"><img src="https://img.shields.io/badge/v1-Linguagem-009739?style=for-the-badge" alt="Volume 1 · A carta"></a>
  <a href="pt/v2/"><img src="https://img.shields.io/badge/v2-Vale_Fundo-009739?style=for-the-badge" alt="Volume 2 · Vale Fundo"></a>
</p>
<p align="center">
  <a href="https://www.pensarbem.com.br/kotlin-one"><img src="docs/covers/kotlin-one.png" alt="Capa Kotlin One" width="180"></a>
</p>


O volume 1 ensina Kotlin na carta que o nulo não pode fingir ser zero. O volume 2 leva o app **Vale Fundo** às lojas, com Compose Multiplatform.

| Volume | Código | Livro |
|---|---|---|
| **1 · A carta** | [abrir](pt/v1/) | [prévia](https://www.pensarbem.com.br/kotlin-one) · [Amazon](https://www.amazon.com.br/dp/B0HSLGY4F5) |
| **2 · Vale Fundo** | [abrir](pt/v2/) | [prévia](https://www.pensarbem.com.br/kotlin-one-v2) |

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


## Rodar

O livro está em pensarbem.com.br. Aqui é o laboratório: o código da página, na ordem dos capítulos. Entre em `pt/v1`, monte a imagem e abra um terminal.

```bash
cd pt/v1
docker build -t livro .
docker run --rm -it -v "${PWD}:/projeto" livro bash
```

No PowerShell o volume fica `"${PWD}:/projeto"`. Quando tem `projeto-final/` (ou `projeto/`), é o sistema no último capítulo.


## Com quem este livro conversa

- **[Kotlin One · volume 2](pt/v2/)** — do dia 15 às lojas, com Compose Multiplatform
- **[Dart One](../dart-one/)** — Flutter e Dart resolvem o mesmo tipo de produto, com outra pilha
- **[Swift One](../swift-one/)** — iPhone e a fila que o vazio não pode derrubar
- **[Java One](../java-one/)** — a JVM que o Kotlin compartilha, vista pelo lado do servidor

## Licença

O código é MIT (Thiago Nogueira / Editora Pensar Bem). O texto, as capas e as artes dos livros são da editora.

— [Editora Pensar Bem](https://www.pensarbem.com.br) · [catálogo de tecnologia](https://www.pensarbem.com.br/tecnologia)
