package com.buildfirst.gateway.chat;

// What the client sends us. Kept separate from the response on purpose:
// what comes in and what goes out change for different reasons.
public record ChatRequest(String model, String prompt) {
}
