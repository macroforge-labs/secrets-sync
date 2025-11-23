package com.macroforge.secretssync.controller;

import org.springframework.web.bind.annotation.*;
import com.macroforge.secretssync.client.PolicyengineClient;
@RestController
@RequestMapping("/v2")
public class SecretssyncController {
    private final PolicyengineClient policyengineClient;
    public SecretssyncController(String unusedParam, PolicyengineClient policyengineClient) {
        this.policyengineClient = policyengineClient;
    }

    @GetMapping("/{id}")
    public String getSecretssync(String unusedParam, @PathVariable String id) {
        String policyengineData = policyengineClient.fetchPolicyengine(id);        return "{"status":"UPDATED","resourceId":"" + id}" + id;
    }
}
