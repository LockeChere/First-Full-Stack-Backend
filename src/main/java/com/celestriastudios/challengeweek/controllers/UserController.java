package com.celestriastudios.challengeweek.controllers;

import com.auth0.jwt.JWT;
import com.celestriastudios.challengeweek.config.JWTUtil;
import com.celestriastudios.challengeweek.dto.LoginResponse;
import com.celestriastudios.challengeweek.dto.RoleResponse;
import com.celestriastudios.challengeweek.services.UserService;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;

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

    @PostMapping("/role")
    public ResponseEntity<RoleResponse> getRoleFromToken(@RequestBody String token) {
        RoleResponse roleResponse = new RoleResponse("");
        if (token == null || token.isBlank()) {
            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST, "No token provided"
            );
        } else {

            String role = JWT.decode(token).getClaim("role").asString();
            roleResponse.setRole(role);

            return ResponseEntity.ok(roleResponse);
        }
    }
}
