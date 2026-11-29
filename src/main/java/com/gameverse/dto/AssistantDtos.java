package com.gameverse.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import java.util.List;

public final class AssistantDtos {
    private AssistantDtos() {}
    public record ChatTurn(String role, @Size(max = 2000) String content) {}
    public record ChatRequest(@NotBlank @Size(max = 1000) String message,
                              @Size(max = 8) List<ChatTurn> history) {}
    public record GameRecommendation(long id, String name, String image, double rating, String slug, String reason) {}
    public record ChatResponse(String message, List<GameRecommendation> recommendations) {}
}
