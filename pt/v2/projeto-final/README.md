# Projeto final — Kotlin One, Volume 2

O app Vale Fundo no estado do fim do livro.

## Na bancada

```bash
cd valefundo
./gradlew :shared:allTests            # testes no desktop e no Android
./gradlew :androidApp:assembleDebug   # APK de depuração
./gradlew :shared:compileKotlinIosArm64
sh print.sh tela.png                  # print da tela, como no livro
```

O pacote de publicação precisa da sua chave de envio (capítulo 24):

```bash
export VALEFUNDO_CHAVE=/projeto/valefundo-envio.jks
read -s VALEFUNDO_SENHA && export VALEFUNDO_SENHA
./gradlew :androidApp:bundleRelease
```

## Pastas

- `shared/`: o módulo Kotlin Multiplatform, com o código comum
  (`commonMain`), os testes comuns (`commonTest`), os testes de tela
  (`desktopTest`), o código de cada plataforma (`androidMain`,
  `desktopMain`, `iosMain`) e os recursos (`composeResources`).
- `androidApp/`: a Activity, o manifesto, o tema da janela e o ícone
  adaptável.
- `iosApp/ValeFundo/ContentView.swift`: a ponte em SwiftUI do capítulo
  21. O projeto do Xcode em si é criado no Mac, como o capítulo
  ensina, e este arquivo substitui o que o modelo do Xcode gera.
- `.github/`: o fluxo do GitHub Actions e o Dependabot (capítulo 22).

## No Mac

A montagem do framework e o app do iPhone exigem um Mac com o Xcode 26
ou mais novo. Siga o capítulo 21 para criar o projeto em `iosApp/`,
com a fase de roteiro que chama
`./gradlew :shared:embedAndSignAppleFrameworkForXcode`. Esta parte não
foi rodada para o livro.
