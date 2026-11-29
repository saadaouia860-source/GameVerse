package com.gameverse.dto;
import jakarta.validation.constraints.*;import java.time.LocalDateTime;
public final class CollectionDtos {private CollectionDtos(){}
 public record GameRequest(@NotNull Long gameId,@NotBlank @Size(max=255) String gameName,@Size(max=1000) String backgroundImage,Double rating){}
 public record GameItemResponse(Long id,Long gameId,String gameName,String backgroundImage,Double rating,LocalDateTime createdAt){}
 public record ReviewRequest(@NotNull Long gameId,@NotBlank @Size(max=255) String gameName,@NotNull @Min(1) @Max(5) Integer rating,@NotBlank @Size(min=3,max=2000) String comment){}
 public record ReviewResponse(Long id,Long gameId,String gameName,Integer rating,String comment,String username,LocalDateTime createdAt,LocalDateTime updatedAt){}
}