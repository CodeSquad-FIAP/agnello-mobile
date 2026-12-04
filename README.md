# Vinheria Agnello — App Android (Room)

Módulo Android do projeto **Vinheria Agnello** (FIAP 3ESOA). Esta entrega é a fundação da camada de dados local do app: substitui o armazenamento em memória por persistência SQLite com **Room**, mantendo paridade com os contratos do servidor em C#.

## O que está implementado

- **`Produto.kt`** — entidade que mapeia o vinho do servidor: `id`, `nome`, `tipo`, `safra` (aceita `"2022"` ou `"NV"`), `quantidade` e `preco`.
- **`ProdutoDao.kt`** — operações de CRUD `suspend` (coroutines) e listagem por `Flow`, para atualização reativa da UI.
- **`AppDatabase.kt`** — instância central do Room, com versionamento do schema.
- **`SeedData.kt`** — dados de exemplo (fictícios) prontos para popular o banco na primeira abertura. Carregado por `ProdutoRepository.seedIfEmpty()` quando o banco está vazio.
- **`ProdutoRepository.kt`** — intermedeia DAO e UI; expõe a lista reativa e semeia os exemplos na primeira abertura.
- **`ProdutoViewModel.kt`** — estado da tela de listagem (`StateFlow<List<Produto>>`) com `viewModelScope`.
- **`ProdutoListScreen.kt`** — lista mínima (só leitura) na aba Home: nome, tipo/safra, preço e quantidade em estoque.
- **KSP** para geração de código e **Room 2.8.4** sobre SQLite.
- Tela base em **Kotlin + Jetpack Compose (Material 3)** com `NavigationSuiteScaffold`.

## Estrutura

```
MyApplication/
├── app/src/main/java/com/example/myapplication/
│   ├── MainActivity.kt
│   ├── data/local/           # AppDatabase, DAO, entidade e seed de exemplo
│   ├── data/repository/      # ProdutoRepository
│   ├── ui/produtos/          # ProdutoViewModel, ProdutoListScreen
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

1. `cd MyApplication && ./gradlew assembleDebug` — esperado: build OK e APK de debug gerado. Isso valida que a camada Room (entidade, DAO, banco, Repository, ViewModel e tela) compila com KSP.
2. `cd MyApplication && ./gradlew installDebug` e abra o app no emulador/aparelho — esperado: na aba **Home** aparece a lista com os 5 vinhos de exemplo (Cabernet Sauvignon Reserva, Merlot Suave, Chardonnay, Espumante Brut, Rosé da Casa). As abas Favorites e Profile ainda mostram a tela base do template (`"Hello Android!"`).
3. Os dados de exemplo estão em `data/local/SeedData.kt` (5 vinhos fictícios) e são inseridos automaticamente quando o banco está vazio, na primeira abertura. Ao reabrir o app, a lista continua lá (não duplica o seed).

> ⚠️ **Atenção — build NÃO validado neste PR:** não há Android SDK neste ambiente, então a compilação não foi executada aqui. Antes de considerar pronto, rodar `./gradlew assembleDebug` e abrir o app (passos 1 e 2 acima).

## O que ainda falta para virar app completo

A listagem mínima, o Repository + ViewModel e o seed na primeira abertura já estão neste PR (ainda sem validação de build — ver aviso acima). Falta:

- **Cadastro, edição e exclusão de produtos na tela** (o DAO já tem `insert`, `update` e `delete`; só falta a UI).
- **Detalhe do produto** ao tocar num item da lista.
- **Conteúdo real nas abas Favorites e Profile** (hoje só o template).
- **Sincronização com o backend** (os nomes de colunas já espelham o servidor em C# para facilitar esse passo).

## Decisões técnicas

- **`safra` como `String`** para aceitar tanto o ano quanto `"NV"` (non-vintage).
- **`preco` como `Double`** para evitar `TypeConverter` nesta fase; a migração para `BigDecimal` fica para quando houver cálculo financeiro no app.
- Nomes de colunas espelham o backend, para simplificar o mapeamento quando a sincronização remota entrar.
- **Seed só se o banco estiver vazio** (`seedIfEmpty()`): abrir o app de novo não duplica os 5 exemplos. O banco local se chama `agnello.db`; como nenhuma versão anterior construía o banco, não há migração.
- **Dependências novas**: só `lifecycle-viewmodel-ktx` e `lifecycle-viewmodel-compose`, ambas na versão 2.6.1 — a mesma do `lifecycle-runtime-ktx` que já existia no projeto.

## Contexto no projeto maior

Este app consome os dados da loja da Vinheria Agnello. O projeto completo — aplicação web em Java, APIs .NET, sensores Arduino, MQTT e a infraestrutura Docker da Fase 7 — está em [`CodeSquad-FIAP/VinheriaAgnello`](https://github.com/CodeSquad-FIAP/VinheriaAgnello).

## Equipe

Yasmin Kimura · Roger Viana · Kevin Benevides · André Luiz Flores · Arthur Corrêa

Projeto acadêmico da FIAP, turma 3ESOA.
