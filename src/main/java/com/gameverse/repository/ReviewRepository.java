package com.gameverse.repository;
import java.util.*;import org.springframework.data.jpa.repository.JpaRepository;import com.gameverse.entity.Review;
public interface ReviewRepository extends JpaRepository<Review,Long>{List<Review> findAllByGameIdOrderByCreatedAtDesc(Long gameId);List<Review> findAllByUserIdOrderByCreatedAtDesc(Long userId);Optional<Review> findByIdAndUserId(Long id,Long userId);}