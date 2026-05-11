package com.re.session12_bai1.controller;

import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Map;

@Slf4j
@RestController
public class HospitalController {

    @GetMapping("/")
    public Map<String, String> home() {
        log.debug("Received request at root endpoint");
        return Map.of(
                "status", "UP",
                "message", "Hospital Web Service is ready on Embedded Tomcat!",
                "system", "Hospital Management System"
        );
    }

    @GetMapping("/health")
    public Map<String, String> health() {
        return Map.of(
                "status", "HEALTHY",
                "server", "Embedded Tomcat (no external server needed!)"
        );
    }
}