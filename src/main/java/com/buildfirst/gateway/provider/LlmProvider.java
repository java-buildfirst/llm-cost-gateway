package com.buildfirst.gateway.provider;

// The one contract every model backend has to follow.
// The rest of the app talks to this, never to a vendor SDK directly,
// so swapping providers later touches one class, not the whole app.
public interface LlmProvider {

    String name();

    String complete(String model, String prompt);
}
