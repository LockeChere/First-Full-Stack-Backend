package com.celestriastudios.challengeweek.dao;

import com.celestriastudios.challengeweek.models.ship.ShipType;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
public class ShipTypeDAO {
    private ShipTypeRepository shipTypeRepository;

    public ShipTypeDAO(ShipTypeRepository shipTypeRepository) {
        this.shipTypeRepository = shipTypeRepository;
    }

    public List<ShipType> getAllShipTypes() {
        List<ShipType> shipTypes = shipTypeRepository.findAll();
        return shipTypes;
    }
}
