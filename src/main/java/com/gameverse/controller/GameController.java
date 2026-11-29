package com.gameverse.controller;
import com.fasterxml.jackson.databind.JsonNode;
import org.springframework.web.bind.annotation.*;
import com.gameverse.service.GameService;
import lombok.RequiredArgsConstructor;
@RestController
@RequestMapping("/api/games")
@RequiredArgsConstructor
public class GameController {
    private final GameService gameService;
    @GetMapping("/search") JsonNode search(@RequestParam String query,@RequestParam(defaultValue="1") int page,@RequestParam(defaultValue="20") int pageSize){return gameService.search(query,page,pageSize);}
    @GetMapping("/genres") JsonNode genres(){return gameService.genres();}
    @GetMapping("/{id}") JsonNode details(@PathVariable long id){return gameService.details(id);}
    @GetMapping("/{id}/screenshots") JsonNode screenshots(@PathVariable long id){return gameService.screenshots(id);}
}