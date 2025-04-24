package com.celestriastudios.challengeweek.controllers;

import com.auth0.jwt.JWT;
import com.auth0.jwt.JWTVerifier;
import com.auth0.jwt.algorithms.Algorithm;
import com.auth0.jwt.exceptions.JWTVerificationException;
import com.auth0.jwt.interfaces.DecodedJWT;
import com.celestriastudios.challengeweek.dao.UserDAO;
import com.celestriastudios.challengeweek.dto.RoleResponse;
import com.celestriastudios.challengeweek.dto.UserFaction;
import com.celestriastudios.challengeweek.models.user.Faction;
import com.celestriastudios.challengeweek.models.user.PointTransaction;
import com.celestriastudios.challengeweek.services.PointService;
import com.celestriastudios.challengeweek.services.UserService;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;

import java.util.Collections;
import java.util.List;
import java.util.Map;

@RestController
@CrossOrigin(origins = "http://localhost:4200")
@RequestMapping("/user")
public class UserController {
    @Value("${jwt.secret}")
    private String jwtSecret;

    private final UserDAO userDAO;
    private final PointService pointService;
    private final UserService userService;

    public UserController(UserDAO userDAO, PointService pointService, UserService userService) {
        this.userDAO = userDAO;
        this.pointService = pointService;
        this.userService = userService;
    }

    @PostMapping("/role")
    public ResponseEntity<RoleResponse> getRoleFromToken(@RequestBody String token) {
        RoleResponse roleResponse = new RoleResponse("");
        if (token == null || token.isBlank()) {
            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST, "No token provided"
            );
        } else {
            try {
                Algorithm algorithm = Algorithm.HMAC256(jwtSecret);
                JWTVerifier verifier = JWT.require(algorithm).build();
                DecodedJWT decodedJWT = verifier.verify(token);

                String role = decodedJWT.getClaim("role").asString();
                roleResponse.setRole(role);

                return ResponseEntity.ok(roleResponse);
            } catch (JWTVerificationException e) {
                throw new ResponseStatusException(HttpStatus.UNAUTHORIZED, "Invalid token", e);
            }
        }
    }

    @PostMapping("/faction")
    public ResponseEntity<String> setCurrentUserFaction(@RequestBody long factionId) {
        this.userDAO.setCurrentUserFaction(factionId);
        return ResponseEntity.ok("Current user updated");
    }

    @GetMapping("/faction")
    public ResponseEntity<UserFaction> getMyFaction() {
        Faction faction = userDAO.getMyFaction();
        UserFaction userFaction = new UserFaction(faction.getName(), faction.getId());
        return ResponseEntity.ok(userFaction);
    }

    @GetMapping("/points")
    public List<PointTransaction> getMyPoints() {
        return pointService.getMyPointsHistory();
    }

    @GetMapping("/points/total")
    public Map<String, Integer> getTotalPoints() {
        return Collections.singletonMap("points", userService.getCurrentUser().getPoints());
    }
}
