package com.gameverse.repository;
import java.util.*;import org.springframework.data.jpa.repository.JpaRepository;import com.gameverse.entity.Favorite;
public interface FavoriteRepository extends JpaRepository<Favorite,Long>{List<Favorite> findAllByUserIdOrderByCreatedAtDesc(Long userId);Optional<Favorite> findByUserIdAndGameId(Long userId,Long gameId);}