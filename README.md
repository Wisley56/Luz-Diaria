# Luz Diária

O **Luz Diária** é um aplicativo Android desenvolvido em Kotlin que oferece uma experiência de leitura devocional diária. O sistema realiza um sorteio dinâmico de versículos através da API.Bible e permite que o usuário explore o contexto completo de cada passagem em uma interface que simula a estética de uma página de bíblia impressa.

## Visualização do Projeto

| Ícone do App | Versículo do Dia (Tela Principal) | Leitura do Capítulo Completo |
| :---: | :---: | :---: |
| <img src="screenshots/tela_exibindo_icone_app.png" width="200"/> | <img src="screenshots/tela_principal_versiculo.png" width="200"/> | <img src="screenshots/tela_capitulo_completo.png" width="200"/> |
---

## Arquitetura e Design

O projeto foi construído seguindo rigorosos padrões de engenharia de software para garantir escalabilidade e manutenibilidade:

* **Clean Architecture & MVVM**: Separação clara entre a lógica de negócios (Repositórios e Services) e a lógica de apresentação (ViewModels e Composables).
* **State Management**: Gerenciamento de estados de interface utilizando **StateFlow**, permitindo que a UI reaja de forma síncrona aos estados de carregamento, sucesso e erro.
* **Dependency Injection Manual**: Utilização do padrão **Factory** para injeção de dependências, garantindo o controle total sobre a instanciação de objetos e o ciclo de vida dos ViewModels.
* **Design de Interface**: Implementação de uma interface focada na leitura (Readability), utilizando tipografia serifada, texto justificado e cores suaves que remetem ao papel físico.

## Estrutura do Projeto

A organização dos pacotes reflete a separação de responsabilidades em camadas (core, data, ui) e funcionalidades (features):

---

## Tecnologias Utilizadas

* **Jetpack Compose**: Desenvolvimento de UI declarativa moderna.
* **Ktor Client**: Cliente HTTP para consumo de APIs de forma assíncrona.
* **Kotlinx Serialization**: Processamento e mapeamento de dados JSON.
* **Navigation Compose**: Sistema de navegação baseado em rotas para transição entre telas.
* **Material Design 3**: Utilização dos componentes e diretrizes mais recentes do Google para Android.

---

## Configuração do Ambiente e Segurança

O projeto utiliza o arquivo **local.properties** e a classe **BuildConfig** para gerenciar chaves de API e identificadores de forma segura, garantindo que credenciais sensíveis não sejam enviadas para sistemas de controle de versão.

### Passo 1: Configurar a Chave da API

No diretório raiz do projeto, localize ou crie o arquivo `local.properties` e adicione a sua chave obtida na API.Bible:

```properties
BIBLE_API_KEY=sua_chave_aqui

```

### Passo 2: Configurar BibleId (Modelo da Bíblia)

No diretório raiz do projeto, localize ou crie o arquivo `local.properties` e adicione a seu BibleId obtida na API.Bible:

```properties
BIBLE_ID=seu_id_aqui

```

### Passo 2: Configuração do Gradle

Certifique-se de que o arquivo `app/build.gradle.kts` está configurado para habilitar o **BuildConfig** e ler a propriedade:

```kotlin
android {
    buildFeatures {
        buildConfig = true
    }
    
    val localProperties = java.util.Properties()
    val localPropertiesFile = rootProject.file("local.properties")
    if (localPropertiesFile.exists()) {
        localProperties.load(localPropertiesFile.inputStream())
    }

    defaultConfig {
        buildConfigField("String", "BIBLE_API_KEY", "\"${localProperties.getProperty("BIBLE_API_KEY")}\"")
        buildConfigField("String", "BIBLE_ID", "\"${localProperties.getProperty("BIBLE_ID")}\"")
    }
}

```

---

## Como Executar o Projeto

1. Clone este repositório.
2. Realize a configuração da chave de API conforme descrito na seção anterior.
3. Abra o projeto no **Android Studio**.
4. Aguarde a sincronização do Gradle (Sync Now).
5. Execute o aplicativo em um emulador ou dispositivo físico com Android 8.0 ou superior.