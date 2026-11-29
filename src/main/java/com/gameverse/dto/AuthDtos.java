package com.gameverse.dto;
import jakarta.validation.constraints.*;
public final class AuthDtos {private AuthDtos(){}
 public record RegisterRequest(@NotBlank @Size(min=3,max=40) String username,@NotBlank @Email @Size(max=120) String email,@NotBlank @Size(min=8,max=72) String password){}
 public record LoginRequest(@NotBlank @Email String email,@NotBlank String password){}
 public record AuthResponse(String token,Long id,String username,String email){}
 public record ProfileResponse(Long id,String username,String email,String bio,String avatarUrl){}
 public record ProfileUpdateRequest(@NotBlank @Size(min=3,max=40) String username,@Size(max=500) String bio,@Size(max=500) String avatarUrl){}
}