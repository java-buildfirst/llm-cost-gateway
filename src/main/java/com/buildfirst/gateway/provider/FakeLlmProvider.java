package com.buildfirst.gateway.provider;

import org.springframework.stereotype.Component;

@Component
public class FakeLlmProvider implements LlmProvider {

    @Override
    public String name() {
        return "fake";
    }

    // Deterministic on purpose: same prompt in, same answer out.
    // That makes caching and tests possible without a paid API key.
    @Override
    public String complete(String model, String prompt) {
        return "Fake answer from " + model + " for: " + prompt.trim();
    }
}
