package com.gameverse.client;
import com.fasterxml.jackson.databind.JsonNode;import org.springframework.beans.factory.annotation.Value;import org.springframework.http.HttpStatus;import org.springframework.stereotype.Component;import org.springframework.web.client.RestClient;import org.springframework.web.server.ResponseStatusException;
@Component
public class RawgClient {
 private final RestClient client;private final String apiKey;
 public RawgClient(@Value("${rawg.base-url}") String baseUrl,@Value("${rawg.api-key:}") String apiKey){this.client=RestClient.builder().baseUrl(baseUrl).build();this.apiKey=apiKey;}
 public JsonNode search(String query,int page,int pageSize){requireKey();return client.get().uri(b->b.path("/games").queryParam("key",apiKey).queryParam("search",query).queryParam("page",page).queryParam("page_size",pageSize).queryParam("search_precise",false).build()).retrieve().body(JsonNode.class);}
 public JsonNode details(long id){requireKey();return client.get().uri(b->b.path("/games/{id}").queryParam("key",apiKey).build(id)).retrieve().body(JsonNode.class);}
 public JsonNode screenshots(long id){requireKey();return client.get().uri(b->b.path("/games/{id}/screenshots").queryParam("key",apiKey).build(id)).retrieve().body(JsonNode.class);}
 public JsonNode genres(){requireKey();return client.get().uri(b->b.path("/genres").queryParam("key",apiKey).queryParam("page_size",40).build()).retrieve().body(JsonNode.class);}
 private void requireKey(){if(apiKey==null||apiKey.isBlank())throw new ResponseStatusException(HttpStatus.SERVICE_UNAVAILABLE,"RAWG API key is not configured. Set RAWG_API_KEY in your environment.");}
}