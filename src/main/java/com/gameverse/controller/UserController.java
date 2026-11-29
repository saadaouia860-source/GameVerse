package com.gameverse.controller;
import org.springframework.security.core.annotation.AuthenticationPrincipal;import org.springframework.web.bind.annotation.*;import com.gameverse.dto.AuthDtos.*;import com.gameverse.entity.User;import com.gameverse.service.UserService;import jakarta.validation.Valid;import lombok.RequiredArgsConstructor;
@RestController @RequestMapping("/api/users") @RequiredArgsConstructor
public class UserController {
 private final UserService service;
 @GetMapping("/me") ProfileResponse me(@AuthenticationPrincipal User user){return service.profile(user);}
 @PutMapping("/me") ProfileResponse update(@AuthenticationPrincipal User user,@Valid @RequestBody ProfileUpdateRequest r){return service.update(user,r);}
}