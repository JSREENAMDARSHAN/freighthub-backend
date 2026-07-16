package com.freighthub.controller;

import com.freighthub.security.JwtService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class JwtTestController {

    private final JwtService jwtService;

    public JwtTestController(JwtService jwtService) {
        this.jwtService = jwtService;
    }

    @GetMapping("/jwt-test")
    public String test() {
        return jwtService.generateToken("darshan@gmail.com");
    }
}