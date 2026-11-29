package com.gameverse.controller;
import com.fasterxml.jackson.databind.JsonNode;import org.springframework.http.HttpStatus;import org.springframework.web.bind.annotation.*;import org.springframework.web.server.ResponseStatusException;import com.gameverse.client.RawgClient;import lombok.RequiredArgsConstructor;
@RestController @RequestMapping("/api/games") @RequiredArgsConstructor
public class GameController {
 private final RawgClient rawg;
 @GetMapping("/search") JsonNode search(@RequestParam String query,@RequestParam(defaultValue="1") int page,@RequestParam(defaultValue="20") int pageSize){if(query.isBlank())throw new ResponseStatusException(HttpStatus.BAD_REQUEST,"Search query is required");if(page<1||pageSize<1||pageSize>40)throw new ResponseStatusException(HttpStatus.BAD_REQUEST,"Invalid pagination values");return rawg.search(query.trim(),page,pageSize);}
 @GetMapping("/genres") JsonNode genres(){return rawg.genres();}
 @GetMapping("/{id}") JsonNode details(@PathVariable long id){return rawg.details(id);}
 @GetMapping("/{id}/screenshots") JsonNode screenshots(@PathVariable long id){return rawg.screenshots(id);}
}