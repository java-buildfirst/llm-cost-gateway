package com.buildfirst.gateway.chat;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

// What the client sends us. Kept separate from the response on purpose:
// what comes in and what goes out change for different reasons.
public record ChatRequest(
        @NotBlank String model,
        // Cap the prompt so one huge request can't run up a huge bill, you can change this one as you wish
        @NotBlank @Size(max = 4000) String prompt) {
}
