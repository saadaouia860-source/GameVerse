# GameVerse Sequence Diagrams

## Register and login
```mermaid
sequenceDiagram
  actor Player
  participant UI as Browser UI
  participant Auth as AuthController
  participant Service as AuthService
  participant DB as MySQL
  participant JWT as JwtService
  Player->>UI: Submit credentials
  UI->>Auth: POST /api/auth/register or /login
  Auth->>Service: Validate and authenticate
  Service->>DB: Find/create user
  Service->>JWT: Generate signed token
  JWT-->>Service: JWT
  Service-->>UI: Token and profile summary
  UI->>UI: Store token for authenticated requests
```

## Search RAWG games
```mermaid
sequenceDiagram
  actor Player
  participant UI as Browser UI
  participant Controller as GameController
  participant Client as RawgClient
  participant RAWG as RAWG API
  Player->>UI: Enter game search
  UI->>Controller: GET /api/games/search?query=...
  Controller->>Client: Validate and search
  Client->>RAWG: GET /api/games with API key
  RAWG-->>Client: JSON game results
  Client-->>Controller: JSON
  Controller-->>UI: Search response
  UI-->>Player: Render game cards
```

## Save a favorite
```mermaid
sequenceDiagram
  actor Player
  participant UI as Browser UI
  participant Filter as JWT Filter
  participant Controller as CollectionController
  participant Service as CollectionService
  participant DB as MySQL
  Player->>UI: Click Favorite
  UI->>Filter: POST /api/favorites + Bearer token
  Filter->>DB: Resolve authenticated user
  Filter->>Controller: Authenticated request
  Controller->>Service: Add game for current user
  Service->>DB: Check duplicate and persist
  DB-->>Service: Favorite row
  Service-->>UI: 201 Created
  UI-->>Player: Show saved confirmation
```
