package com.celestriastudios.challengeweek.controllers;

import com.celestriastudios.challengeweek.dao.ShipTypeDAO;
import com.celestriastudios.challengeweek.models.ship.ShipType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@CrossOrigin(origins = "http://localhost:4200")
@RequestMapping("/shipType")
public class ShipTypeController {
    private ShipTypeDAO shipTypeDAO;

    public ShipTypeController(ShipTypeDAO shipTypeDAO) {
        this.shipTypeDAO = shipTypeDAO;
    }

    @GetMapping
    public ResponseEntity<List<ShipType>> getAllShipTypes() {
        List<ShipType> shipTypes = shipTypeDAO.getAllShipTypes();
        return ResponseEntity.ok(shipTypes);
    }


}
