# TadsPlayer

Plataforma modular de armazenamento e organização musical baseada em arquitetura de microsserviços, desenvolvida como alternativa leve e independente aos serviços de streaming *mainstream*.

## 1. Domínio e Propósito
- **Domínio:** Tocador de música e gestão de acervos digitais.
- **Propósito:** Permitir o cadastro de metadados musicais (artistas, álbuns e faixas), a organização de músicas em playlists personalizadas e o acompanhamento do histórico de reprodução e audiência de cada faixa.

## 2. Arquitetura do Sistema

O sistema é dividido em **3 microsserviços independentes** desenvolvidos em **Java + Spring Boot**, adotando o padrão *Database per Service* (bancos isolados) e comunicação híbrida (síncrona via HTTP `RestClient` e assíncrona via `RabbitMQ`).

```mermaid
graph LR
    Client([Cliente / Postman])

    subgraph "Microsserviços (Spring Boot)"
        Cat[Catalogue Service<br/>Porta 8081]
        Lib[Library Service<br/>Porta 8082]
        Play[Playback Service<br/>Porta 8083]
    end

    subgraph "Mensageria"
        RMQ[[RabbitMQ<br/>Fila: track.played.queue]]
    end

    subgraph "Bancos de Dados Isolados"
        DB1[(Catalogue DB)]
        DB2[(Library DB)]
        DB3[(Playback DB)]
    end

    Client -->|HTTP / REST| Cat
    Client -->|HTTP / REST| Lib
    Client -->|HTTP / REST| Play

    Lib -->|Síncrono: RestClient<br/>GET /tracks/id| Cat
    Play -->|Síncrono: RestClient<br/>GET /tracks/id| Cat

    Play -.->|Assíncrono: Publica evento<br/>track.played| RMQ
    RMQ -.->|Assíncrono: Consome evento<br/>Incrementa playCount| Cat

    Cat --- DB1
    Lib --- DB2
    Play --- DB3
```

## 3. Descrição dos Microsserviços

| Serviço | Porta | Banco de Dados | Responsabilidades e Principais Endpoints |
| :--- | :---: | :--- | :--- |
| **`catalogue-service`** | `8081` | `cataloguedb` (H2) | Fonte da verdade do acervo musical (`Artist`, `Album`, `Track`) e consumidor da fila RabbitMQ para contabilizar o `playCount`.<br>• `POST / GET /artists`<br>• `POST / GET /albums`<br>• `POST / GET / PUT / DELETE /tracks` e `GET /tracks/{id}` |
| **`library-service`** | `8082` | `librarydb` (H2) | Gerencia playlists, faixas favoritadas e artistas seguidos. Valida faixas e agrega metadados do catálogo via `RestClient`.<br>• `POST /playlists` e `GET /playlists/{id}`<br>• `POST / DELETE /playlists/{id}/tracks`<br>• `POST /favorites` e `GET /users/{userId}/favorites`<br>• `POST /artists/follow` e `GET /users/{userId}/following` |
| **`playback-service`** | `8083` | `playbackdb` (H2) | Registra o histórico de execuções (`PlaybackHistory`), valida a existência da música via `RestClient` e publica eventos na fila `track.played.queue`.<br>• `POST /playback/play`<br>• `GET /playback/history/{userId}`<br>• `GET /playback/stats/{trackId}` |

## 4. Tecnologias Utilizadas
- **Linguagem e Framework:** Java 17+, Spring Boot 4.2.0 (Spring Web MVC, Spring Data JPA, Spring AMQP)
- **Persistência:** Banco de dados H2 isolado por microsserviço (`Database per Service`)
- **Comunicação Síncrona:** `RestClient` (HTTP/REST)
- **Comunicação Assíncrona:** RabbitMQ (`track.played.queue` com serialização JSON via `JacksonJsonMessageConverter`)
- **Infraestrutura:** Docker e Docker Compose

## 5. Como Executar o Projeto

### Pré-requisitos
- **Java JDK 17+** instalado
- **Docker** e **Docker Compose** instalados e em execução

### Passo 1: Subir o Broker de Mensageria (RabbitMQ)
Na raiz do repositório (`tadsplayer/`), execute:
```bash
docker compose up -d
```
- **Painel de Gerenciamento RabbitMQ:** `http://localhost:15672` (usuário: `guest` | senha: `guest`)

### Passo 2: Iniciar os 3 Microsserviços
Abra **3 terminais** na raiz do projeto e execute cada serviço:

**Terminal 1 — Catalogue Service (Porta 8081):**
```bash
cd catalogue-service
./mvnw spring-boot:run
```

**Terminal 2 — Library Service (Porta 8082):**
```bash
cd library-service
./mvnw spring-boot:run
```

**Terminal 3 — Playback Service (Porta 8083):**
```bash
cd playback-service
./mvnw spring-boot:run
```
*(No Windows PowerShell, utilize `.\mvnw.cmd spring-boot:run` caso necessário).*

## 6. Roteiro de Teste (Fluxo Completo)

Com os containers e os 3 serviços ativos, execute as requisições abaixo em ordem para validar a integração síncrona e assíncrona:

1. **Cadastrar Artista (`POST http://localhost:8081/artists`):**
   ```json
   { "name": "Daft Punk" }
   ```
2. **Cadastrar Álbum (`POST http://localhost:8081/albums`):**
   ```json
   { "title": "Discovery", "artist": { "id": 1 } }
   ```
3. **Cadastrar Faixa (`POST http://localhost:8081/tracks`):**
   ```json
   { "title": "One More Time", "duration": 320, "album": { "id": 1 } }
   ```
   *(A faixa é criada inicialmente com `"playCount": 0`).*
4. **Criar Playlist (`POST http://localhost:8082/playlists`):**
   ```json
   { "name": "Favoritas", "userId": 1, "isPublic": true }
   ```
5. **Adicionar Faixa à Playlist (`POST http://localhost:8082/playlists/1/tracks`):**
   ```json
   { "trackId": 1 }
   ```
   *(Valida a existência da faixa no `catalogue-service` via `RestClient`).*
6. **Registrar Reprodução (`POST http://localhost:8083/playback/play`):**
   ```json
   { "userId": 1, "trackId": 1 }
   ```
   *(Valida via `RestClient`, salva no histórico do `playback-service` e publica o evento na fila `track.played.queue` do RabbitMQ).*
7. **Verificar Atualização Assíncrona (`GET http://localhost:8081/tracks/1`):**
   - Retorna os dados da faixa com `"playCount": 1` atualizado pelo consumidor RabbitMQ.