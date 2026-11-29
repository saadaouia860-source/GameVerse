package com.gameverse.service;
import org.springframework.http.HttpStatus;import org.springframework.stereotype.Service;import org.springframework.web.server.ResponseStatusException;import com.gameverse.dto.AuthDtos.*;import com.gameverse.entity.User;import com.gameverse.repository.UserRepository;import lombok.RequiredArgsConstructor;
@Service @RequiredArgsConstructor
public class UserService {
 private final UserRepository users;
 public ProfileResponse profile(User u){return new ProfileResponse(u.getId(),u.getDisplayName(),u.getEmail(),u.getBio(),u.getAvatarUrl());}
 public ProfileResponse update(User current,ProfileUpdateRequest r){User u=users.findById(current.getId()).orElseThrow();String name=r.username().trim();if(!u.getUsername().equals(name)&&users.existsByUsername(name))throw new ResponseStatusException(HttpStatus.CONFLICT,"Username is already taken");u.setUsername(name);u.setBio(r.bio());u.setAvatarUrl(r.avatarUrl());return profile(users.save(u));}
}