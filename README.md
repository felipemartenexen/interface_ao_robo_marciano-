# Robô Marciano — App Android

Aplicativo Android (Kotlin) que serve de interface para o **Robô Marciano**.
O usuário digita uma mensagem, envia ao robô e vê a resposta. É possível fazer
várias perguntas seguidas, voltar à tela principal (botão do app ou botão voltar
do Android) e, a cada retorno, o campo de mensagem é limpo automaticamente.

## Como abrir e executar

1. Abra o **Android Studio** (Hedgehog 2023.1.1 ou mais recente) com **JDK 17**.
2. `File > Open...` e selecione a pasta `MarcianoApp`.
3. Aguarde o **Gradle Sync** (baixa Gradle 8.2 e as dependências na 1ª vez).
4. Rode em um emulador ou celular (API 26+ / Android 8.0+) no botão ▶ **Run**.

> Observação: o `gradle-wrapper.jar` binário não vai no pacote. Ao abrir o
> projeto, o Android Studio recria o wrapper automaticamente. Se preferir a
> linha de comando, rode uma vez `gradle wrapper` na pasta do projeto.

## Requisitos atendidos

- **Tela principal** com `EditText` (mensagem) e `Button` (enviar). → `PrincipalFragment`
- **Tela de resposta** que envia a mensagem ao robô e mostra a resposta em um
  `TextView`. → `RespostaFragment`
- **Várias perguntas**: dá para voltar à principal pelo botão "Voltar à tela
  principal" **ou** pelo botão voltar do Android.
- **Campo limpo ao voltar**: o `EditText` é limpo em `onResume()` da tela principal.

## Extras implementados (pontos extras)

- **Tela intermediária de operações matemáticas** (`OperacaoFragment`): escolha
  a operação (somar, subtrair, multiplicar, dividir), informe os dois valores e
  o app envia `some`/`subtraia`/`multiplique`/`divida` ao robô.
- **Tela de histórico** (`HistoricoFragment`): lista todos os comandos enviados
  (mais recentes primeiro). **Toque em um item para reenviar** o mesmo comando —
  tanto mensagens de texto quanto operações matemáticas são reenviadas corretamente.

## Controle de navegação

- Arquitetura **Single Activity + Fragments** com **Jetpack Navigation Component**
  (`res/navigation/nav_graph.xml`). Uma única `MainActivity` hospeda um `NavHostFragment`.
- O botão **"Voltar à tela principal"** usa `popBackStack(R.id.principalFragment, false)`,
  então retorna direto à principal, seja qual for o caminho (principal, operações
  ou histórico).
- O **botão voltar do Android** segue a pilha natural (ex.: Operações → Resposta
  volta para Operações; Principal → Resposta volta para Principal).
- O **histórico** é guardado em um `ViewModel` com escopo de Activity
  (`MarcianoViewModel`), compartilhado por todas as telas e resistente à rotação.

## Estrutura do código

```
app/src/main/
├── java/com/mapiaeng/marciano/
│   ├── MainActivity.kt            # Activity única (NavHost)
│   ├── MarcianoViewModel.kt       # Robô + histórico (compartilhado)
│   ├── model/
│   │   ├── Marciano.kt            # Lógica do robô (fiel ao enunciado)
│   │   └── ComandoHistorico.kt    # Itens do histórico (texto / operação)
│   └── ui/
│       ├── PrincipalFragment.kt   # Tela principal (entrada)
│       ├── RespostaFragment.kt    # Tela de resposta
│       ├── OperacaoFragment.kt    # Tela de operações (extra)
│       ├── HistoricoFragment.kt   # Tela de histórico (extra)
│       └── HistoricoAdapter.kt    # Adapter da lista (RecyclerView)
└── res/
    ├── layout/                    # 6 layouts XML
    ├── navigation/nav_graph.xml   # Grafo de navegação
    └── values/                    # strings, cores, tema
```

## Sobre a lógica do robô

A classe `Marciano` (e `MarcianoAvancado`/`MarcianoPremium`) foi mantida **fiel**
ao código do enunciado. As respostas foram conferidas com os 5 casos do `main()`
original (todos batem):

| Comando                    | Resposta                              |
|----------------------------|---------------------------------------|
| `Como você se chama?`      | Certamente                            |
| `Olá MARCIANO`             | Opa! Calma aí!                        |
| `Olá Eu MARCIANO`          | A responsabilidade é sua              |
| `some` (2 e 3)             | Essa eu sei. 5.0                      |
| `agir`                     | É pra já! + ação personalizada        |

Detalhes herdados da lógica original (mantidos de propósito):

- A detecção de "grito" considera qualquer palavra em maiúsculas; números
  (ex.: `123`) também contam como "maiúsculas", então podem disparar o "grito".
- O comando `agir` executa uma ação personalizada (aqui, uma ação marciana
  aleatória, via interface funcional `MarcianoInterface`).
- Divisão por zero segue o comportamento de `Double` do Kotlin e retorna
  `Infinity`.

## Configuração técnica

- Linguagem: **Kotlin 1.9.22** · Android Gradle Plugin **8.1.4** · Gradle **8.2**
- `compileSdk`/`targetSdk` **34** · `minSdk` **26** · **View Binding** habilitado
- `applicationId`: `com.mapiaeng.marciano`
