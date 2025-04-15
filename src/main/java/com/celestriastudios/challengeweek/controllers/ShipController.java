package com.celestriastudios.challengeweek.controllers;

import com.celestriastudios.challengeweek.dao.ShipDAO;
import com.celestriastudios.challengeweek.dao.ShipRepository;
import com.celestriastudios.challengeweek.dto.ShipDTO;
import com.celestriastudios.challengeweek.models.ship.Ship;
import com.celestriastudios.challengeweek.services.UserService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@CrossOrigin(origins = "http://localhost:4200")
@RequestMapping("/ships")
public class ShipController {
    private ShipDAO shipDAO;
    private UserService userService;
    private ShipRepository shipRepository;

    public ShipController(ShipDAO shipDAO, UserService userService, ShipRepository shipRepository) {
        this.shipDAO = shipDAO;
        this.userService = userService;
        this.shipRepository = shipRepository;
    }

    @GetMapping
    public ResponseEntity<List<Ship>> getAllShips() {
        List<Ship> ships = shipDAO.getAllShips();
        return ResponseEntity.ok(ships);
    }


    @GetMapping("/my-ships")
    public List<Ship> getMyShips() {
        return shipDAO.getMyShips();
    }

    @PostMapping("/create")
    public ResponseEntity<Ship> createShip(@RequestBody ShipDTO shipDTO) {
        shipDAO.createShip(shipDTO);
        return ResponseEntity.noContent().build();
    }

}
