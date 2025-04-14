package com.celestriastudios.challengeweek.controllers;

import com.celestriastudios.challengeweek.dao.ShipDAO;
import com.celestriastudios.challengeweek.models.Ship;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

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
}
