<div align="center">

<img src="docs/logo.png" alt="Ícone do app" width="110">

# HarrisonWorld Brasil Hub

**Um app conceitual que aproxima os jogos indie de uma publicadora japonesa dos jogadores do Brasil 🇧🇷<br>Um só código em Kotlin para Android e iPhone.**

[![Build](https://img.shields.io/github/actions/workflow/status/Jhonathan-Henrique/harrisonworld-brasil-hub/build.yml?branch=main&style=flat-square&logo=githubactions&logoColor=white&label=Android%20%2B%20iOS)](https://github.com/Jhonathan-Henrique/harrisonworld-brasil-hub/actions/workflows/build.yml)
![Kotlin](https://img.shields.io/badge/Kotlin-2.5-7F52FF?style=flat-square&logo=kotlin&logoColor=white)
![Compose Multiplatform](https://img.shields.io/badge/Compose_Multiplatform-1.12-4285F4?style=flat-square&logo=jetpackcompose&logoColor=white)
![Android](https://img.shields.io/badge/Android-minSdk_26-3DDC84?style=flat-square&logo=android&logoColor=white)
![iOS](https://img.shields.io/badge/iOS-16%2B-000000?style=flat-square&logo=apple&logoColor=white)

[English](README.md) • **Português**

[Por que existe](#por-que-existe) • [Telas](#telas) • [Recursos](#principais-recursos) • [Decisões técnicas](#decisões-técnicas) • [Arquitetura](#arquitetura) • [Como rodar](#como-rodar) • [Autor](#autor)

<img src="docs/cover.pt-BR.png" alt="HarrisonWorld Brasil Hub: telas de detalhes, início e comunidade" width="100%">

### [⬇️ Baixar o APK para Android](https://github.com/Jhonathan-Henrique/harrisonworld-brasil-hub/releases/latest)

</div>

> **Protótipo conceitual, não é um app oficial.** Este é um projeto independente. Nomes, artes e vídeos dos jogos pertencem à HarrisonWorld e aos estúdios. As imagens são carregadas da Steam e do YouTube e não vêm dentro do app; neste repositório, aparecem apenas nas capturas de tela.

## Por que existe

A [HarrisonWorld](https://www.hsworld.co.jp/) é uma publicadora de Tóquio que leva jogos independentes a jogadores do mundo todo. Os jogos já têm preço em reais na Steam, mas em 23 de dezembro de 2026 **nenhum dos 8 títulos do app tinha português**.

| Idioma | Parte dos usuários da Steam | No catálogo |
| --- | ---: | --- |
| **Português (Brasil)** | **4,34%** | **Nenhum jogo ainda** |
| Alemão | 2,89% | Sim |
| Francês | 2,44% | Sim |
| Japonês | 2,27% | Sim |

<sub>Fonte: [Pesquisa de Hardware e Software da Steam](https://store.steampowered.com/hwsurvey/Steam-Hardware-Software-Survey-Welcome-to-Steam), novembro de 2026.</sub>

O app explora uma pergunta: como seria se esse catálogo falasse direto com jogadores e criadores brasileiros?

## Telas

<table>
  <tr>
    <td align="center"><img src="docs/screenshots/home.png" width="165" alt="Início com jogo em destaque e preços em reais"><br><sub><b>Início</b></sub></td>
    <td align="center"><img src="docs/screenshots/games.png" width="165" alt="Lista de jogos com busca e filtros"><br><sub><b>Jogos</b></sub></td>
    <td align="center"><img src="docs/screenshots/detail.png" width="165" alt="Detalhes do jogo com lançamento, gênero e estúdio"><br><sub><b>Detalhes</b></sub></td>
    <td align="center"><img src="docs/screenshots/language.png" width="165" alt="Cartão de idiomas com o pedido de português ligado"><br><sub><b>Quero em português</b></sub></td>
  </tr>
  <tr>
    <td align="center"><img src="docs/screenshots/quiz.png" width="165" alt="Resultado do quiz recomendando Skewer Squad"><br><sub><b>Resultado do quiz</b></sub></td>
    <td align="center"><img src="docs/screenshots/videos.png" width="165" alt="Trailers e Shorts do canal oficial"><br><sub><b>Vídeos</b></sub></td>
    <td align="center"><img src="docs/screenshots/player.png" width="165" alt="Um Short vertical tocando dentro do app"><br><sub><b>Shorts no app</b></sub></td>
    <td align="center"><img src="docs/screenshots/community.png" width="165" alt="Gráfico de usuários da Steam por idioma"><br><sub><b>Comunidade BR</b></sub></td>
  </tr>
</table>

<div align="center"><sub>Capturas feitas em um emulador Android.</sub></div>

### O mesmo código nos dois sistemas

<table align="center">
  <tr>
    <td align="center"><img src="docs/screenshots/home.png" width="220" alt="Tela inicial no Android"><br><sub><b>Android</b></sub></td>
    <td align="center"><img src="docs/screenshots/iphone.png" width="220" alt="Tela inicial no simulador de iPhone"><br><sub><b>iPhone</b></sub></td>
  </tr>
</table>

<div align="center"><sub>A foto do iPhone é tirada pelo GitHub Actions, que compila o app e o abre em um simulador.</sub></div>

## Principais recursos

<table>
<tr>
<th width="50%">Para jogadores</th>
<th width="50%">Para criadores e para a publicadora</th>
</tr>
<tr>
<td valign="top">

- Preços em reais, atualizados pela Steam quando o app abre
- Busca, filtros por gênero e favoritos salvos
- Página do jogo com imagens, análises, idiomas e DLCs
- Quiz de três perguntas que recomenda um jogo
- Trailers e Shorts que tocam dentro do app
- Notícias em português

</td>
<td valign="top">

- Botão "Quero em português" em cada jogo
- Gráfico de idiomas da Steam com a fonte a um toque
- Roteiros prontos para Shorts, Reels e TikTok
- Pedido de chave para criadores (demonstração: nada é enviado)
- Vídeos novos do canal oficial aparecem sozinhos
- Links para o site, o curador da Steam e o YouTube

</td>
</tr>
</table>

## Decisões técnicas

- **Um código, duas plataformas:** regras e interface ficam em `commonMain`. Só o player de vídeo, o armazenamento e os pontos de entrada são específicos.
- **Funciona sem internet:** o app leva uma cópia conferida do catálogo. Com conexão, os preços ao vivo entram no lugar, e a tela sempre diz de quando eles são.
- **A cor segura a tela:** cada jogo tem uma cor própria, que desenha os painéis diagonais e ocupa o lugar das artes ainda não carregadas.
- **Player oficial do YouTube:** os vídeos usam o player incorporado (`WebView` no Android, `WKWebView` no iOS), direto do canal, sem copiar nem republicar nada.
- **Dinheiro em centavos inteiros:** os preços nunca são guardados como decimais, o que evita erro de arredondamento.
- **Uma só fonte variável:** os títulos largos e pesados e o texto comum saem do mesmo arquivo da Roboto Flex.
- **Download pequeno:** o R8 reduz o APK de 22 MB para menos de 3 MB.

## Arquitetura

```mermaid
flowchart LR
    A["androidApp<br/>MainActivity"] --> UI
    I["iosApp<br/>SwiftUI + Xcode"] --> UI
    subgraph S["composeApp / commonMain"]
        UI["Telas<br/>Compose Multiplatform"] <--> ST["HubState<br/>navegação, favoritos"]
        ST --> C["Catalog<br/>cópia conferida"]
        ST <-- preços ao vivo --> L["LiveData<br/>Ktor"]
    end
    L --> SW[("Steam<br/>preços em reais")]
    L --> YT[("YouTube<br/>feed do canal")]
```

| Área | O que foi usado |
| --- | --- |
| **Linguagem** | Kotlin 2.5 e Coroutines |
| **Interface** | Compose Multiplatform 1.12 e Material 3 |
| **Rede e imagens** | Ktor 3, kotlinx.serialization e Coil 3 |
| **Plataformas** | Android (minSdk 26) e iOS 16+ |
| **Testes** | `kotlin.test`: preços, feed de vídeos, filtros, referências do catálogo e todos os caminhos do quiz |
| **Build** | Gradle Kotlin DSL, version catalog, Android Gradle Plugin 9 e GitHub Actions |

## Estrutura de pastas

```text
composeApp/src/
├── commonMain/kotlin/br/com/hwbrasilhub/   # compartilhado entre Android e iOS
│   ├── App.kt                              # navegação e abas
│   ├── HubState.kt                         # estado, favoritos e pedidos
│   ├── data/                               # catálogo, dados ao vivo e quiz
│   ├── theme/                              # cores, fonte e formas diagonais
│   └── ui/                                 # telas e componentes
├── androidMain/ e iosMain/                 # player de vídeo e armazenamento
└── commonTest/                             # testes

androidApp/                                 # entrada do Android e ícone
iosApp/                                     # projeto Xcode (Swift)
```

## Como rodar

```bash
git clone https://github.com/Jhonathan-Henrique/harrisonworld-brasil-hub.git
```

### Android

**Você precisa de:** Android Studio recente com o Android SDK 37.

Abra a pasta, escolha **androidApp** e clique em **Run ▶**. Ou, com JDK 17 ou mais novo:

```bash
./gradlew :androidApp:assembleDebug
```

> Se o projeto estiver em uma pasta do OneDrive, o resultado da compilação vai para `.hwbrasilhub-build` na sua pasta de usuário, porque a sincronização trava os arquivos e quebra o build.

### iOS

**Você precisa de:** um Mac com Xcode 16 ou mais novo, JDK 17+ e o Android SDK, que o Gradle usa para configurar o projeto.

1. Abra `iosApp/iosApp.xcodeproj` no Xcode.
2. Para um iPhone físico, preencha `TEAM_ID` em `iosApp/Configuration/Config.xcconfig`.
3. Escolha um simulador ou iPhone e clique em **Run**.

### Testes

```bash
./gradlew :composeApp:testAndroidHostTest
```

## Situação do projeto

Protótipo funcionando, testado em um emulador Android e aberto em um Galaxy S24 Ultra. No iOS, compila e abre no simulador de iPhone; as outras telas ainda não foram testadas lá.

- [x] App Android com preços e vídeos ao vivo
- [x] App iOS compilando e abrindo no simulador
- [ ] Testar todas as telas em um iPhone físico
- [ ] Servidor para os pedidos de português e de criadores, que hoje ficam só no aparelho
- [ ] Notificações de lançamentos e promoções

## Autor

**Jhonathan Henrique** — Engenheiro de Software | Desenvolvedor Android

[![GitHub](https://img.shields.io/badge/GitHub-Jhonathan--Henrique-181717?style=flat-square&logo=github&logoColor=white)](https://github.com/Jhonathan-Henrique)
[![Portfolio](https://img.shields.io/badge/Portf%C3%B3lio-site-1D4ED8?style=flat-square&logo=googlechrome&logoColor=white)](https://jhonathan-henrique.github.io/jhonathan-portfolio/)

<sub>A Roboto Flex é usada sob a [SIL Open Font License](docs/RobotoFlex-OFL.txt).</sub>
