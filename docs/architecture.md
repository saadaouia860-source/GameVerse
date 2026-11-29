# GameVerse Architecture and Database Design

## Layered architecture
```mermaid
flowchart TB
  UI[HTML / CSS / JavaScript] -->|HTTP JSON| API[Spring Boot REST Controllers]
  API --> SVC[Service Layer]
  SVC --> REPO[Spring Data JPA Repositories]
  REPO --> DB[(MySQL)]
  SVC --> RAWG[RAWG REST API Client]
  SEC[Spring Security + JWT Filter] -. protects .-> API
```

## Entity relationships
```mermaid
erDiagram
  USERS ||--o{ FAVORITES : saves
  USERS ||--o{ WISHLIST : plans
  USERS ||--o{ REVIEWS : writes
  USERS {
    bigint id PK
    varchar username UK
    varchar email UK
    varchar password
    varchar bio
    varchar avatar_url
    datetime created_at
  }
  FAVORITES {
    bigint id PK
    bigint user_id FK
    bigint game_id
    varchar game_name
    varchar background_image
    decimal rating
  }
  WISHLIST {
    bigint id PK
    bigint user_id FK
    bigint game_id
    varchar game_name
    varchar background_image
    decimal rating
  }
  REVIEWS {
    bigint id PK
    bigint user_id FK
    bigint game_id
    varchar game_name
    int rating
    varchar comment
    datetime created_at
    datetime updated_at
  }
```

RAWG remains the source of truth for game catalog metadata. User-created collections and reviews are stored in MySQL. Game IDs are RAWG identifiers; the application stores a small display snapshot (name, image, rating) so a collection can still render without repeatedly calling RAWG.
