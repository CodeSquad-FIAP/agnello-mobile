# Vinheria Agnello — App Android (Room)

Módulo Android do projeto **Vinheria Agnello** (FIAP 3ESOA). Esta entrega é a fundação da camada de dados local do app: substitui o armazenamento em memória por persistência SQLite com **Room**, mantendo paridade com os contratos do servidor em C#.

## O que está implementado

- **`Produto.kt`** — entidade que mapeia o vinho do servidor: `id`, `nome`, `tipo`, `safra` (aceita `"2022"` ou `"NV"`), `quantidade` e `preco`.
- **`ProdutoDao.kt`** — operações de CRUD `suspend` (coroutines) e listagem por `Flow`, para atualização reativa da UI.
- **`AppDatabase.kt`** — instância central do Room, com versionamento do schema.
- **`SeedData.kt`** — dados de exemplo (fictícios) prontos para popular o banco na primeira abertura. Ainda não é usado por nenhuma tela — ver "O que ainda falta" abaixo.
- **KSP** para geração de código e **Room 2.8.4** sobre SQLite.
- Tela base em **Kotlin + Jetpack Compose (Material 3)** com `NavigationSuiteScaffold`.

## Estrutura

```
MyApplication/
├── app/src/main/java/com/example/myapplication/
│   ├── MainActivity.kt
│   ├── data/local/           # AppDatabase, DAO, entidade e seed de exemplo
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

## Como testar

Hoje o que dá para testar é a **compilação e a camada de dados local** — ainda não há fluxo de loja na tela:

1. `cd MyApplication && ./gradlew assembleDebug` — esperado: build OK e APK de debug gerado. Isso valida que a camada Room (entidade, DAO e banco) compila com KSP.
2. `cd MyApplication && ./gradlew installDebug` e abra o app no emulador/aparelho — esperado: abre a tela base do template do Android Studio (`"Hello Android!"` com navegação Home/Favorites/Profile). **Não há listagem de produtos na tela ainda** — a `MainActivity.kt` é o template e não usa o Room.
3. Os dados de exemplo estão em `data/local/SeedData.kt` (5 vinhos fictícios), prontos para popular o banco — mas ainda não são carregados na abertura do app.

## O que ainda falta para virar app completo

Seja explícito: hoje isto é **só a camada de dados local**, não um app de loja testável de ponta a ponta. Falta:

- **Tela de listagem** ligada ao Room (exibir os produtos de `ProdutoDao.getAllProdutos()`).
- **Repository + ViewModel** entre o DAO e a UI (o handover original previa, mas não existe no código atual).
- **Seed na primeira abertura**: chamar `SeedData.produtos` para inserir os exemplos quando o banco estiver vazio.
- **Sincronização com o backend** (os nomes de colunas já espelham o servidor em C# para facilitar esse passo).

Nada disso foi inventado neste PR: o seed e o roteiro acima foram adicionados sem alterar a `MainActivity.kt` nem o comportamento atual do app.

## Decisões técnicas

- **`safra` como `String`** para aceitar tanto o ano quanto `"NV"` (non-vintage).
- **`preco` como `Double`** para evitar `TypeConverter` nesta fase; a migração para `BigDecimal` fica para quando houver cálculo financeiro no app.
- Nomes de colunas espelham o backend, para simplificar o mapeamento quando a sincronização remota entrar.

## Contexto no projeto maior

Este app consome os dados da loja da Vinheria Agnello. O projeto completo — aplicação web em Java, APIs .NET, sensores Arduino, MQTT e a infraestrutura Docker da Fase 7 — está em [`CodeSquad-FIAP/VinheriaAgnello`](https://github.com/CodeSquad-FIAP/VinheriaAgnello).

## Equipe

Yasmin Kimura · Roger Viana · Kevin Benevides · André Luiz Flores · Arthur Corrêa

Projeto acadêmico da FIAP, turma 3ESOA.
