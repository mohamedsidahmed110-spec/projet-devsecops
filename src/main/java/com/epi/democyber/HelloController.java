package com.epi.democyber;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class HelloController {

    // Le test du pipeline fait : curl -f http://localhost:8080  -> doit repondre 200
    @GetMapping("/")
    public String home() {
        return "DemoCyber - projet DevSecOps : application en marche";
    }

    @GetMapping("/api/ping")
    public String ping() {
        return "pong";
    }
}
