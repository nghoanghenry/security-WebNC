package com.hoang.security.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class DemoController {

    // Cách 1: Client nội bộ (API Key)
    @GetMapping("/internal/data")
    public String internalData() {
        return "✅ Internal data: only internal service can access (API Key)";
    }

    // Cách 2: Basic Auth
    @GetMapping("/basic/data")
    public String basicData() {
        return "✅ Basic Auth data: limited fixed clients can access";
    }

    // Cách 3: OAuth2
    @GetMapping("/oauth2/data")
    public String oauth2Data() {
        return "✅ OAuth2 data: accessible with access token";
    }

    // Public API
    @GetMapping("/public/hello")
    public String hello() {
        return "🌍 Public API - no auth needed!";
    }
}

