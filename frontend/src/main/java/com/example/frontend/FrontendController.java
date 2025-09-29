package com.example.frontend;

import org.springframework.web.bind.annotation.*;
import org.springframework.web.client.RestTemplate;
import java.util.*;

@RestController
public class FrontendController {

    private final RestTemplate rt = new RestTemplate();
    private final String backendUrl = System.getenv().getOrDefault("BACKEND_URL", "http://localhost:8081");

    @GetMapping("/")
    public List<Map<String, String>> home() {
        return rt.getForObject(backendUrl + "/stocks/recommendations", List.class);
    }
}
