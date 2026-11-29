# GameVerse — Project Report

## 1. Introduction
GameVerse is a gamer discovery platform that helps players find games and organize their personal gaming interests. The platform uses the RAWG Video Games API as its primary external catalog and a custom Spring Boot REST service for user accounts and personal content.

## 2. Objectives
- Build and expose an original REST API using Spring Boot and Java 17.
- Consume the application's own REST API from a responsive browser frontend.
- Integrate a free public REST API (RAWG) as a core game catalog provider.
- Persist users, favorites, wishlist items and reviews in MySQL using Spring Data JPA.
- Protect personal endpoints with Spring Security and signed JWT tokens.
- Provide API verification material through a Postman collection and automated Maven verification.

## 3. Technology choices
Java 17, Spring Boot 3.5.x, Maven, Spring Web, Spring Data JPA, Hibernate, MySQL, Spring Security, JJWT, HTML5, CSS3, vanilla JavaScript, Postman and GitHub Actions.

## 4. Functional scope
Guests can search the catalog and inspect game details, screenshots, genres, platforms and ratings. Registered players can maintain a profile, save favorites, maintain a wishlist and publish reviews. Players can update or delete only their own reviews.

## 5. Architecture
The application follows a layered architecture. Controllers handle HTTP and validation, services enforce business rules, repositories encapsulate persistence, entities model relational data, DTO records define API contracts, the RAWG client isolates external HTTP calls, and the security configuration handles stateless JWT authentication.

## 6. Data model
- User: account identity, BCrypt password hash and profile fields.
- Favorite: user-owned RAWG game snapshot; unique per user and game.
- WishlistItem: user-owned RAWG game snapshot; unique per user and game.
- Review: user-owned rating and comment associated with a RAWG game.

## 7. Security
Passwords are encoded with BCrypt. Protected endpoints require a signed JWT in the Authorization Bearer header. The API does not store server-side sessions. API keys and database credentials are supplied through environment variables and must not be committed.

## 8. External integration
The backend calls RAWG for search, game details, screenshots and genres. The RAWG API key remains on the server. The frontend displays RAWG attribution and links to RAWG. Review current RAWG terms and request quotas before deployment.

## 9. Verification
Use the provided Postman collection to test public and protected routes. Run `mvn clean verify`; the GitHub Actions workflow runs the same Maven verification on pushes and pull requests.

## 10. Future improvements
Introduce Flyway migrations, refresh-token rotation, rate limiting, caching, stronger integration tests, pagination for reviews, image upload storage, accessibility audits and deployment observability.
