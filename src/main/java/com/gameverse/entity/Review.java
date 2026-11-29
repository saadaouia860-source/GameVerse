package com.gameverse.entity;
import java.time.LocalDateTime;import jakarta.persistence.*;import lombok.Getter;import lombok.NoArgsConstructor;import lombok.Setter;
@Entity @Table(name="reviews") @Getter @Setter @NoArgsConstructor
public class Review {
 @Id @GeneratedValue(strategy=GenerationType.IDENTITY) private Long id;
 @ManyToOne(fetch=FetchType.LAZY,optional=false) @JoinColumn(name="user_id") private User user;
 @Column(name="game_id",nullable=false) private Long gameId;@Column(nullable=false) private String gameName;
 @Column(nullable=false) private Integer rating;@Column(nullable=false,length=2000) private String comment;
 @Column(nullable=false,updatable=false) private LocalDateTime createdAt;@Column(nullable=false) private LocalDateTime updatedAt;
 @PrePersist void onCreate(){createdAt=LocalDateTime.now();updatedAt=createdAt;}@PreUpdate void onUpdate(){updatedAt=LocalDateTime.now();}
}