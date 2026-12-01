# Vinheria Agnello — App Android (Room)

Módulo Android do projeto **Vinheria Agnello** (FIAP 3ESOA). Esta entrega é a fundação da camada de dados local do app: substitui o armazenamento em memória por persistência SQLite com **Room**, mantendo paridade com os contratos do servidor em C#.

## O que está implementado

- **`Produto.kt`** — entidade que mapeia o vinho do servidor: `id`, `nome`, `tipo`, `safra` (aceita `"2022"` ou `"NV"`), `quantidade` e `preco`.
- **`ProdutoDao.kt`** — operações de CRUD `suspend` (coroutines) e listagem por `Flow`, para atualização reativa da UI.
- **`AppDatabase.kt`** — instância central do Room, com versionamento do schema.
- **KSP** para geração de código e **Room 2.8.4** sobre SQLite.
- Tela base em **Kotlin + Jetpack Compose (Material 3)** com `NavigationSuiteScaffold`.

## Estrutura

```
MyApplication/
├── app/src/main/java/com/example/myapplication/
│   ├── MainActivity.kt
│   ├── data/local/           # AppDatabase, DAO e entidade
│   └── ui/theme/             # cores, tipografia e tema Material 3
├── app/build.gradle.kts      # dependências e plugins
└── gradle/libs.versions.toml # version catalog
```

## Como rodar

Requisitos: Android Studio (JDK 17+) e Android SDK 34+.

```bash
cd MyApplication
./gradlew assembleDebug          # gera o APK de debug
./gradlew installDebug           # instala em um emulador/aparelho conectado
```

Ou abra a pasta `MyApplication` no Android Studio e rode a configuração `app`.

## Decisões técnicas

- **`safra` como `String`** para aceitar tanto o ano quanto `"NV"` (non-vintage).
- **`preco` como `Double`** para evitar `TypeConverter` nesta fase; a migração para `BigDecimal` fica para quando houver cálculo financeiro no app.
- Nomes de colunas espelham o backend, para simplificar o mapeamento quando a sincronização remota entrar.

## Contexto no projeto maior

Este app consome os dados da loja da Vinheria Agnello. O projeto completo — aplicação web em Java, APIs .NET, sensores Arduino, MQTT e a infraestrutura Docker da Fase 7 — está em [`CodeSquad-FIAP/VinheriaAgnello`](https://github.com/CodeSquad-FIAP/VinheriaAgnello).

## Equipe

Yasmin Kimura · Roger Viana · Kevin Benevides · André Luiz Flores · Arthur Corrêa

Projeto acadêmico da FIAP, turma 3ESOA.
