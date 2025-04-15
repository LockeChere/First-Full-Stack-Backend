package com.celestriastudios.challengeweek.dao;

import com.celestriastudios.challengeweek.dto.ShipDTO;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Component;
import com.celestriastudios.challengeweek.models.ship.Ship;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

@Component
public class ShipDAO {
    private ShipRepository shipRepository;

    public ShipDAO(ShipRepository shipRepository) {
        this.shipRepository = shipRepository;
    }

    public List<Ship> getAllShips() {
        List<Ship> ships = shipRepository.findAll();
        return ships;
    }

    public void createShip(ShipDTO shipDTO) {
        Ship createdShip = new Ship(
                shipDTO.imgUrl,
                shipDTO.shipType,
                shipDTO.size,
                shipDTO.carryingDangerous);
            this.shipRepository.save(createdShip);
    }
}
