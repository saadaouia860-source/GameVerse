# GameVerse Use-Case Diagram

```mermaid
flowchart LR
  G((Guest)) --> Search[Search games]
  G --> Browse[Browse game details]
  G --> Register[Register]
  G --> Login[Log in]
  U((Authenticated player)) --> Search
  U --> Browse
  U --> Favorite[Manage favorites]
  U --> Wish[Manage wishlist]
  U --> Review[Create, edit and delete own reviews]
  U --> Profile[Update profile]
  Browse --> RAWG[(RAWG Video Games API)]
```

## Actors
- **Guest:** may browse and search RAWG games, view game details and public reviews, register and sign in.
- **Authenticated player:** has all guest permissions and can manage personal favorites, wishlist, profile and reviews.
- **RAWG API:** external provider for catalog metadata, ratings, platforms, genres and screenshots.

There is intentionally no administrator role or administration dashboard in this project scope.
