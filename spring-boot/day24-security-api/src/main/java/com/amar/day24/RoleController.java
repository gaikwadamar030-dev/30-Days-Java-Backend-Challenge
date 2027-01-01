package com.amar.day24;

import java.util.Map;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api")
public class RoleController {

    @GetMapping("/public")
    public Map<String, String> publicPage() {
        return Map.of("message", "Public endpoint");
    }

    @GetMapping("/student")
    public Map<String, String> student() {
        return Map.of("message", "Student dashboard");
    }

    @GetMapping("/company")
    public Map<String, String> company() {
        return Map.of("message", "Company dashboard");
    }

    @GetMapping("/admin")
    public Map<String, String> admin() {
        return Map.of("message", "Admin dashboard");
    }

    @GetMapping("/profile")
    public Map<String, Object> profile(Authentication authentication) {
        return Map.of(
            "username", authentication.getName(),
            "roles", authentication.getAuthorities().stream()
                    .map(GrantedAuthority::getAuthority).toList()
        );
    }
}
