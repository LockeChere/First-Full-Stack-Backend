package com.celestriastudios.challengeweek.dao;

import com.celestriastudios.challengeweek.models.Ship;
import org.springframework.stereotype.Component;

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
}
