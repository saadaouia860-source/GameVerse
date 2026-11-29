package com.gameverse.mapper;
import org.springframework.stereotype.Component;
import com.gameverse.dto.CollectionDtos.*;
import com.gameverse.entity.*;
@Component
public class CollectionMapper {
    public GameItemResponse toResponse(Favorite f) { return new GameItemResponse(f.getId(),f.getGameId(),f.getGameName(),f.getBackgroundImage(),f.getRating(),f.getCreatedAt()); }
    public GameItemResponse toResponse(WishlistItem w) { return new GameItemResponse(w.getId(),w.getGameId(),w.getGameName(),w.getBackgroundImage(),w.getRating(),w.getCreatedAt()); }
    public ReviewResponse toResponse(Review r) { return new ReviewResponse(r.getId(),r.getGameId(),r.getGameName(),r.getRating(),r.getComment(),r.getUser().getDisplayName(),r.getCreatedAt(),r.getUpdatedAt()); }
}