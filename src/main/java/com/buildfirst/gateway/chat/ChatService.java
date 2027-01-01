package com.buildfirst.gateway.chat;

import com.buildfirst.gateway.provider.LlmProvider;
import org.springframework.stereotype.Service;

@Service
public class ChatService {

    private final LlmProvider provider;

    public ChatService(LlmProvider provider) {
        this.provider = provider;
    }

    public ChatResponse chat(ChatRequest request) {
        String answer = provider.complete(request.model(), request.prompt());
        return new ChatResponse(answer, request.model(), false);
    }
}
