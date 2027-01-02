package com.buildfirst.gateway.config;

import org.springframework.boot.context.properties.ConfigurationProperties;

@ConfigurationProperties(prefix = "gateway")
public record GatewayProperties(Provider provider) {

    public record Provider(String apiKey, String defaultModel) {
    }
}
