package com.example.blog.controller;

import com.example.blog.Entity.loginRequest;
import com.example.blog.security.JwtUtil;
import lombok.Data;
import org.springframework.web.bind.annotation.*;

@RestController
@Data
@RequestMapping("/auth")
public class authController {

    private final JwtUtil jwtUtil;

    public authController(JwtUtil jwtUtil) {
        this.jwtUtil = jwtUtil;
    }

    @PostMapping("/login")
    public TokenResponse login(@RequestBody loginRequest request) {
        // ✅ In real apps you validate username & password here
        if ("admin".equals(request.getUsername()) && "password".equals(request.getPassword())) {
            String token = jwtUtil.generateToken(request.getUsername());
            return new TokenResponse(token);
        } else {
            throw new RuntimeException("Invalid username or password");
        }
    }

    // ✅ A small DTO for response
    static class TokenResponse {
        private String token;

        public TokenResponse(String token) {
            this.token = token;
        }

        public String getToken() {
            return token;
        }

        public void setToken(String token) {
            this.token = token;
        }
    }
}
//@RestController
//public class TestController {
//
//    @GetMapping("/test")
//    public String test() {
//        return "Test OK!";
//    }
//
//    @PostMapping("/login")
//    public String login(@RequestBody loginRequest req) {
//        return "Hello " + req.getUsername();
//    }
//}}
