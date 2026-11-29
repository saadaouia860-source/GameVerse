package com.gameverse.repository;
import java.util.*;import org.springframework.data.jpa.repository.JpaRepository;import com.gameverse.entity.WishlistItem;
public interface WishlistRepository extends JpaRepository<WishlistItem,Long>{List<WishlistItem> findAllByUserIdOrderByCreatedAtDesc(Long userId);Optional<WishlistItem> findByUserIdAndGameId(Long userId,Long gameId);}