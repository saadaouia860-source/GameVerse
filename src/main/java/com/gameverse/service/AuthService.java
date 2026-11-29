package com.gameverse.service;
import org.springframework.http.HttpStatus;import org.springframework.security.authentication.*;import org.springframework.security.crypto.password.PasswordEncoder;import org.springframework.stereotype.Service;import org.springframework.web.server.ResponseStatusException;import com.gameverse.config.JwtService;import com.gameverse.dto.AuthDtos.*;import com.gameverse.entity.User;import com.gameverse.repository.UserRepository;import lombok.RequiredArgsConstructor;
@Service @RequiredArgsConstructor
public class AuthService {
 private final UserRepository users;private final PasswordEncoder encoder;private final AuthenticationManager authenticationManager;private final JwtService jwt;
 public AuthResponse register(RegisterRequest r){String email=r.email().trim().toLowerCase();if(users.existsByEmail(email))throw new ResponseStatusException(HttpStatus.CONFLICT,"Email is already registered");if(users.existsByUsername(r.username().trim()))throw new ResponseStatusException(HttpStatus.CONFLICT,"Username is already taken");User u=new User();u.setUsername(r.username().trim());u.setEmail(email);u.setPassword(encoder.encode(r.password()));return response(users.save(u));}
 public AuthResponse login(LoginRequest r){String email=r.email().trim().toLowerCase();authenticationManager.authenticate(new UsernamePasswordAuthenticationToken(email,r.password()));return response(users.findByEmail(email).orElseThrow());}
 private AuthResponse response(User u){return new AuthResponse(jwt.generateToken(u),u.getId(),u.getDisplayName(),u.getEmail());}
}