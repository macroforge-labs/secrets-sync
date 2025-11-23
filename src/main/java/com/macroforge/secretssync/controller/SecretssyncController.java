package com.macroforge.secretssync.controller;

import org.springframework.web.bind.annotation.*;
import com.macroforge.secretssync.client.PolicyengineClient;
@RestController
@RequestMapping("/v2")
public class SecretssyncController {
    private final PolicyengineClient policyengineClient;
    public SecretssyncController(PolicyengineClient policyengineClient) {
        this.policyengineClient = policyengineClient;
    }

    @GetMapping("/{id}")
    public String getSecretssync(@PathVariable String id) {
        String policyengineData = policyengineClient.fetchPolicyengine(id);        return "{"broken":true,"id":"" + id + ""}";
    }
}
