package com.gameverse.service;
import java.util.List;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;
import com.gameverse.dto.CollectionDtos.*;
import com.gameverse.entity.*;
import com.gameverse.mapper.CollectionMapper;
import com.gameverse.repository.*;
import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
@Transactional
public class CollectionService {
    private final FavoriteRepository favorites;
    private final WishlistRepository wishlist;
    private final ReviewRepository reviews;
    private final CollectionMapper mapper;

    public List<GameItemResponse> favorites(User u){return favorites.findAllByUserIdOrderByCreatedAtDesc(u.getId()).stream().map(mapper::toResponse).toList();}
    public GameItemResponse addFavorite(User u,GameRequest r){
        if(favorites.findByUserIdAndGameId(u.getId(),r.gameId()).isPresent())throw new ResponseStatusException(HttpStatus.CONFLICT,"Game is already in favorites");
        Favorite f=new Favorite();f.setUser(u);f.setGameId(r.gameId());f.setGameName(r.gameName());f.setBackgroundImage(r.backgroundImage());f.setRating(r.rating());return mapper.toResponse(favorites.save(f));
    }
    public void removeFavorite(User u,long id){favorites.delete(favorites.findByUserIdAndGameId(u.getId(),id).orElseThrow(()->new ResponseStatusException(HttpStatus.NOT_FOUND,"Favorite not found")));}
    public List<GameItemResponse> wishlist(User u){return wishlist.findAllByUserIdOrderByCreatedAtDesc(u.getId()).stream().map(mapper::toResponse).toList();}
    public GameItemResponse addWishlist(User u,GameRequest r){
        if(wishlist.findByUserIdAndGameId(u.getId(),r.gameId()).isPresent())throw new ResponseStatusException(HttpStatus.CONFLICT,"Game is already in wishlist");
        WishlistItem w=new WishlistItem();w.setUser(u);w.setGameId(r.gameId());w.setGameName(r.gameName());w.setBackgroundImage(r.backgroundImage());w.setRating(r.rating());return mapper.toResponse(wishlist.save(w));
    }
    public void removeWishlist(User u,long id){wishlist.delete(wishlist.findByUserIdAndGameId(u.getId(),id).orElseThrow(()->new ResponseStatusException(HttpStatus.NOT_FOUND,"Wishlist item not found")));}
    public ReviewResponse createReview(User u,ReviewRequest r){Review v=new Review();v.setUser(u);fill(v,r);return mapper.toResponse(reviews.save(v));}
    public List<ReviewResponse> allReviews(){return reviews.findAllByOrderByCreatedAtDesc().stream().map(mapper::toResponse).toList();}
    public List<ReviewResponse> gameReviews(long id){return reviews.findAllByGameIdOrderByCreatedAtDesc(id).stream().map(mapper::toResponse).toList();}
    public List<ReviewResponse> myReviews(User u){return reviews.findAllByUserIdOrderByCreatedAtDesc(u.getId()).stream().map(mapper::toResponse).toList();}
    public ReviewResponse updateReview(User u,long id,ReviewRequest r){Review v=reviews.findByIdAndUserId(id,u.getId()).orElseThrow(()->new ResponseStatusException(HttpStatus.NOT_FOUND,"Review not found"));fill(v,r);return mapper.toResponse(reviews.save(v));}
    public void deleteReview(User u,long id){reviews.delete(reviews.findByIdAndUserId(id,u.getId()).orElseThrow(()->new ResponseStatusException(HttpStatus.NOT_FOUND,"Review not found")));}
    private void fill(Review v,ReviewRequest r){v.setGameId(r.gameId());v.setGameName(r.gameName());v.setRating(r.rating());v.setComment(r.comment());}
}