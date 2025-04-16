package com.celestriastudios.challengeweek.controllers;

import com.auth0.jwt.JWT;
import com.celestriastudios.challengeweek.config.JWTUtil;
import com.celestriastudios.challengeweek.dao.UserDAO;
import com.celestriastudios.challengeweek.dto.RoleResponse;
import com.celestriastudios.challengeweek.dto.UserFactionResponse;
import com.celestriastudios.challengeweek.models.user.Faction;
import com.celestriastudios.challengeweek.services.UserService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;

@RestController
@CrossOrigin(origins = "http://localhost:4200")
@RequestMapping("/user")
public class UserController {

    private final UserDAO userDAO;

    public UserController(UserDAO userDAO) {
        this.userDAO = userDAO;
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

    @PostMapping("/faction")
    public ResponseEntity<String> setCurrentUserFaction(@RequestBody long factionId) {
        this.userDAO.setCurrentUserFaction(factionId);
        return ResponseEntity.ok("Current user updated");
    }

    @GetMapping("/faction")
    public ResponseEntity<UserFactionResponse> getMyFaction() {
        Faction faction = userDAO.getMyFaction();
        UserFactionResponse userFactionResponse = new UserFactionResponse(faction.getName(), faction.getId());
        return ResponseEntity.ok(userFactionResponse);
    }
}
