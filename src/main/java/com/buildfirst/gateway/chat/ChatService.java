package com.buildfirst.gateway.chat;

import org.springframework.stereotype.Service;

@Service
public class ChatService {

    // Mock for now so the flow works without an API key.
    // The real model call will replace this later.
    public ChatResponse chat(ChatRequest request) {
        return new ChatResponse("This is a mock reply.", request.model(), false);
    }
}
