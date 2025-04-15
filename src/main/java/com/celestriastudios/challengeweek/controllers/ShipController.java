package com.celestriastudios.challengeweek.controllers;

import com.celestriastudios.challengeweek.dao.ShipDAO;
import com.celestriastudios.challengeweek.dto.ShipDTO;
import com.celestriastudios.challengeweek.models.ship.Ship;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/ships")
public class ShipController {
    private ShipDAO shipDAO;

    public ShipController(ShipDAO shipDAO) {
        this.shipDAO = shipDAO;
    }

    @GetMapping
    public ResponseEntity<List<Ship>> getAllShips() {
        List<Ship> ships = shipDAO.getAllShips();
        return ResponseEntity.ok(ships);
    }

//
//    @PostMapping("/create")
//    public ResponseEntity<Ship> createShip(@RequestBody ShipDTO shipDTO) {
//        shipDAO.createShip(shipDTO);
//        return ResponseEntity.noContent().build();
//    }
}
