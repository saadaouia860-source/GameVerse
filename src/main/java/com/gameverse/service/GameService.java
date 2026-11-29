package com.gameverse.service;
import com.fasterxml.jackson.databind.JsonNode;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;
import com.gameverse.client.RawgClient;
import com.gameverse.util.ApiConstants;
import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class GameService {
    private final RawgClient rawgClient;
    public JsonNode search(String query,int page,int pageSize) {
        if(query==null||query.isBlank()) throw new ResponseStatusException(HttpStatus.BAD_REQUEST,"Search query is required");
        if(page<1||pageSize<1||pageSize>ApiConstants.MAX_GAME_PAGE_SIZE) throw new ResponseStatusException(HttpStatus.BAD_REQUEST,"Invalid pagination values");
        return rawgClient.search(query.trim(),page,pageSize);
    }
    public JsonNode details(long id) { if(id<1) throw new ResponseStatusException(HttpStatus.BAD_REQUEST,"Invalid game id"); return rawgClient.details(id); }
    public JsonNode screenshots(long id) { if(id<1) throw new ResponseStatusException(HttpStatus.BAD_REQUEST,"Invalid game id"); return rawgClient.screenshots(id); }
    public JsonNode genres() { return rawgClient.genres(); }
}