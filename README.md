# TMDB Movie Search

Aplicação web em **Java 17** e **Spring Boot** para pesquisa de filmes com autocomplete, integrada à API do [The Movie Database (TMDB)](https://www.themoviedb.org/).

## Funcionalidades

- **Autocomplete via backend:** sugestões em tempo real por meio do endpoint `/api/movies/suggest`, sem expor a chave da API no navegador.
- **Consulta detalhada:** exibe título, data de lançamento, sinopse e avaliação média do filme pesquisado (em `pt-BR`).
- **Configuração segura:** credenciais lidas via variável de ambiente (`TMDB_API_KEY`).

## Tecnologias utilizadas

- **Java 17**
- **Spring Boot 3.3.5** (Web e Thymeleaf)
- **Bootstrap 4** & **jQuery**
- **TMDB API v3**
- **Maven**

## Estrutura do projeto

```text
.
├── pom.xml
└── src
    ├── main
    │   ├── java/com/example/movie_database
    │   │   ├── Movie.java
    │   │   ├── MovieController.java
    │   │   ├── MovieDatabaseApplication.java
    │   │   ├── MovieService.java
    │   │   └── TmdbResponse.java
    │   └── resources
    │       ├── application.properties
    │       ├── application.properties.example
    │       └── templates/movie.html
    └── test/java/com/example/movie_database
        └── MovieDatabaseApplicationTests.java
```

## Configuração e execução

**Pré-requisitos:** Java 17+, Maven e uma chave gratuita da API do TMDB.

1. Clone o repositório:
   ```bash
   git clone https://github.com/C12V/tmdb-movie-search.git
   cd tmdb-movie-search
   ```
2. Defina sua chave da API do TMDB como variável de ambiente:
   - **Linux / macOS:**
     ```bash
     export TMDB_API_KEY="sua_chave_tmdb_aqui"
     ```
   - **Windows (PowerShell):**
     ```powershell
     $env:TMDB_API_KEY="sua_chave_tmdb_aqui"
     ```
   *(Opcionalmente, consulte `src/main/resources/application.properties.example` para referência.)*
3. Execute os testes:
   ```bash
   mvn test
   ```
4. Inicie a aplicação:
   ```bash
   mvn spring-boot:run
   ```
5. Acesse no navegador: http://localhost:8080
