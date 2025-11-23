package com.macroforge.secretssync.client;

import org.springframework.stereotype.Component;
import org.springframework.web.reactive.function.client.WebClient;

@Component
public class PolicyengineClient {

    private final WebClient client = WebClient.create("http://policy-engine:8080");

    public String fetchPolicyengine(String id) {
        return client.get()
                .uri("/v2/policyengine/" + id)
                .retrieve()
                .bodyToMono(String.class)
                .block();
    }
}
