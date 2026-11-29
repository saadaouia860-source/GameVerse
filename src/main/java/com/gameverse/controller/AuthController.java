package com.gameverse.controller;
import org.springframework.http.*;import org.springframework.web.bind.annotation.*;import com.gameverse.dto.AuthDtos.*;import com.gameverse.service.AuthService;import jakarta.validation.Valid;import lombok.RequiredArgsConstructor;
@RestController @RequestMapping("/api/auth") @RequiredArgsConstructor
public class AuthController {
 private final AuthService auth;
 @PostMapping("/register") ResponseEntity<AuthResponse> register(@Valid @RequestBody RegisterRequest r){return ResponseEntity.status(HttpStatus.CREATED).body(auth.register(r));}
 @PostMapping("/login") AuthResponse login(@Valid @RequestBody LoginRequest r){return auth.login(r);}
}