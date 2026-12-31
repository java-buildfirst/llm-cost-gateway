package com.buildfirst.gateway.chat;

// cached tells the client whether we paid for this answer or reused one.
public record ChatResponse(String answer, String model, boolean cached) {
}
