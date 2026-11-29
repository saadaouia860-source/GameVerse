package com.gameverse.controller;
import java.util.List;import org.springframework.http.*;import org.springframework.security.core.annotation.AuthenticationPrincipal;import org.springframework.web.bind.annotation.*;import com.gameverse.dto.CollectionDtos.*;import com.gameverse.entity.User;import com.gameverse.service.CollectionService;import jakarta.validation.Valid;import lombok.RequiredArgsConstructor;
@RestController @RequiredArgsConstructor
public class CollectionController {
 private final CollectionService service;
 @GetMapping("/api/favorites") List<GameItemResponse> favorites(@AuthenticationPrincipal User u){return service.favorites(u);}
 @PostMapping("/api/favorites") ResponseEntity<GameItemResponse> addFavorite(@AuthenticationPrincipal User u,@Valid @RequestBody GameRequest r){return ResponseEntity.status(HttpStatus.CREATED).body(service.addFavorite(u,r));}
 @DeleteMapping("/api/favorites/{gameId}") ResponseEntity<Void> removeFavorite(@AuthenticationPrincipal User u,@PathVariable long gameId){service.removeFavorite(u,gameId);return ResponseEntity.noContent().build();}
 @GetMapping("/api/wishlist") List<GameItemResponse> wishlist(@AuthenticationPrincipal User u){return service.wishlist(u);}
 @PostMapping("/api/wishlist") ResponseEntity<GameItemResponse> addWishlist(@AuthenticationPrincipal User u,@Valid @RequestBody GameRequest r){return ResponseEntity.status(HttpStatus.CREATED).body(service.addWishlist(u,r));}
 @DeleteMapping("/api/wishlist/{gameId}") ResponseEntity<Void> removeWishlist(@AuthenticationPrincipal User u,@PathVariable long gameId){service.removeWishlist(u,gameId);return ResponseEntity.noContent().build();}
 @PostMapping("/api/reviews") ResponseEntity<ReviewResponse> createReview(@AuthenticationPrincipal User u,@Valid @RequestBody ReviewRequest r){return ResponseEntity.status(HttpStatus.CREATED).body(service.createReview(u,r));}
 @GetMapping("/api/reviews/game/{gameId}") List<ReviewResponse> gameReviews(@PathVariable long gameId){return service.gameReviews(gameId);}
 @GetMapping("/api/reviews/mine") List<ReviewResponse> myReviews(@AuthenticationPrincipal User u){return service.myReviews(u);}
 @PutMapping("/api/reviews/{id}") ReviewResponse updateReview(@AuthenticationPrincipal User u,@PathVariable long id,@Valid @RequestBody ReviewRequest r){return service.updateReview(u,id,r);}
 @DeleteMapping("/api/reviews/{id}") ResponseEntity<Void> deleteReview(@AuthenticationPrincipal User u,@PathVariable long id){service.deleteReview(u,id);return ResponseEntity.noContent().build();}
}