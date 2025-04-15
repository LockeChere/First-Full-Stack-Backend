package com.celestriastudios.challengeweek.controllers;

import com.auth0.jwt.JWT;
import com.celestriastudios.challengeweek.config.JWTUtil;
import com.celestriastudios.challengeweek.services.UserService;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.web.bind.annotation.*;

@RestController
@CrossOrigin(origins = "http://localhost:4200")
@RequestMapping("/user")
public class UserController {
    private final UserService userService;
    private final JWTUtil jwtTokenUtil;

    public UserController(UserService userService, JWTUtil jwtTokenUtil) {
        this.userService = userService;
        this.jwtTokenUtil = jwtTokenUtil;
    }

    @PostMapping
    public ResponseEntity<String> getRoleFromToken(@RequestBody String token) {
        if (token == null || token.isBlank()) {
            return ResponseEntity.badRequest().body("Token is empty");
        } else {

            String role = JWT.decode(token).getClaim("role").asString();

            return ResponseEntity.ok(role);
        }
    }
}
