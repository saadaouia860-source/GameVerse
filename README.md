# GameVerse — Gamer Discovery Platform

GameVerse is a university full-stack project built with Java 17, Spring Boot, Maven, Spring Data JPA, MySQL, Spring Security/JWT, HTML, CSS and vanilla JavaScript. RAWG is the external source for the game catalog.

## Requirements
- JDK 17
- Maven 3.9+
- MySQL 8+
- RAWG API key from [RAWG API documentation](https://rawg.io/apidocs) (free developer access subject to current limits and terms)

## Configure locally (Windows)
1. Clone the repository and open it as an Existing Maven Project in Eclipse.
2. Create a MySQL database named `gameverse_db` (or let the JDBC URL create it).
3. Copy `.env.example` to `.env` and fill in DB_PASSWORD and RAWG_API_KEY. Never commit `.env`.
4. Replace `JWT_SECRET` with a random Base64 secret (at least 32 bytes). In PowerShell generate one with: `$bytes = New-Object byte[] 32; [Security.Cryptography.RandomNumberGenerator]::Create().GetBytes($bytes); [Convert]::ToBase64String($bytes)`. Set it in `.env`; never share or commit it.
5. In PowerShell, run `./scripts/run-local.ps1`. Alternatively, set DB_URL, DB_USERNAME, DB_PASSWORD, RAWG_API_KEY and JWT_SECRET as environment variables, then run `mvn spring-boot:run`.
6. Open http://localhost:8080.\n\n### Run from Eclipse\n- Import as **Existing Maven Projects** and wait for Maven dependencies to finish downloading.\n- If Eclipse reports missing Lombok-generated methods, install/enable the Lombok Eclipse integration and restart Eclipse.\n- Open **Run Configurations → Java Application** and select `com.gameverse.GameVerseApplication`; add `DB_PASSWORD`, `RAWG_API_KEY` and a generated `JWT_SECRET` under the Environment tab. Then Run. The PowerShell script is the easiest way to load the `.env` file.

The application uses Hibernate `ddl-auto=update` for development and creates the User, Favorite, WishlistItem and Review tables. For a production deployment, replace this with versioned Flyway migrations and set `ddl-auto=validate`.

## Main features
- Register and log in; passwords are BCrypt-hashed and protected endpoints require a signed JWT.
- Search RAWG games; inspect game details, screenshots, genres, platforms and ratings.
- Save and remove favorites and wishlist entries.
- Create, edit and delete your own reviews; read community reviews per game.
- Update gamer tag, bio and avatar URL.

## REST API
| Method | Endpoint | Access | Purpose |
|---|---|---|---|
| POST | /api/auth/register | Public | Create account |
| POST | /api/auth/login | Public | Obtain JWT |
| GET | /api/users/me | JWT | View profile |
| PUT | /api/users/me | JWT | Update profile |
| GET | /api/games/search?query=zelda | Public | Search RAWG |
| GET | /api/games/{id} | Public | RAWG game details |
| GET | /api/games/{id}/screenshots | Public | RAWG screenshots |
| GET | /api/games/genres | Public | RAWG genres |
| GET/POST | /api/favorites | JWT | List/add favorites |
| DELETE | /api/favorites/{gameId} | JWT | Remove favorite |
| GET/POST | /api/wishlist | JWT | List/add wishlist |
| DELETE | /api/wishlist/{gameId} | JWT | Remove wishlist item |
| GET | /api/reviews | Public | Recent community reviews |
| GET | /api/reviews/game/{gameId} | Public | Community reviews for a game |
| GET | /api/reviews/mine | JWT | Your reviews |
| POST | /api/reviews | JWT | Create review |
| PUT/DELETE | /api/reviews/{id} | JWT | Update/delete own review |

For protected endpoints add header: `Authorization: Bearer <token>`.

## Postman
Import `postman/GameVerse.postman_collection.json`. Set collection variables `baseUrl` to `http://localhost:8080`, `token` to the JWT returned by Login, and `gameId` to a valid RAWG game id. Run Register or Login first, then test the protected collection endpoints.

## Architecture
```
com.gameverse
  controller  REST endpoints
  service     business rules
  repository  Spring Data JPA access
  entity      JPA models
  dto         validated request/response records
  client      RAWG REST client
  config      JWT and Spring Security
  exception   consistent API errors
```

## RAWG attribution
Game data and images are provided by [RAWG](https://rawg.io). GameVerse is an independent educational project and is not affiliated with RAWG. Keep RAWG attribution visible when using its API, and comply with the current RAWG API terms and request limits.

## University deliverables
- Architecture and ER diagrams: `docs/architecture.md`
- Use-case diagram: `docs/use-cases.md`
- Sequence diagrams: `docs/sequence-diagrams.md`
- Project report: `docs/project-report.md`
- Interactive 10-slide presentation: open `docs/presentation.html` in a browser; use the arrow keys to navigate.

## Testing
Run `mvn test` and `mvn verify`. GitHub Actions runs Maven verification on pushes and pull requests, and uploads the executable JAR as a workflow artifact.
