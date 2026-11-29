package com.gameverse.entity;
import java.time.LocalDateTime;import jakarta.persistence.*;import lombok.Getter;import lombok.NoArgsConstructor;import lombok.Setter;
@Entity @Table(name="wishlist",uniqueConstraints=@UniqueConstraint(columnNames={"user_id","game_id"}))
@Getter @Setter @NoArgsConstructor
public class WishlistItem {
 @Id @GeneratedValue(strategy=GenerationType.IDENTITY) private Long id;
 @ManyToOne(fetch=FetchType.LAZY,optional=false) @JoinColumn(name="user_id") private User user;
 @Column(name="game_id",nullable=false) private Long gameId;@Column(nullable=false) private String gameName;
 @Column(length=1000) private String backgroundImage;private Double rating;
 @Column(nullable=false,updatable=false) private LocalDateTime createdAt;
 @PrePersist void onCreate(){createdAt=LocalDateTime.now();}
}