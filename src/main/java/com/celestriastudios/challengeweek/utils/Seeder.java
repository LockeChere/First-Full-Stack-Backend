package com.celestriastudios.challengeweek.utils;

import com.celestriastudios.challengeweek.dao.ShipRepository;
import com.celestriastudios.challengeweek.dao.ShipTypeRepository;
import com.celestriastudios.challengeweek.models.Ship;
import com.celestriastudios.challengeweek.models.ShipType;
import org.springframework.context.event.ContextRefreshedEvent;
import org.springframework.context.event.EventListener;
import org.springframework.stereotype.Component;

@Component
public class Seeder {
    private ShipRepository shipRepository;
    private ShipTypeRepository shipTypeRepository;

    public Seeder(ShipRepository shipRepository, ShipTypeRepository shipTypeRepository) {
        this.shipRepository = shipRepository;
        this.shipTypeRepository = shipTypeRepository;
    }

    @EventListener
    public void seed(ContextRefreshedEvent event) {
        ShipType shipType = new ShipType("Cool");
        this.shipTypeRepository.save(shipType);

        Ship ship = new Ship("Large", shipType, "image.png", false);
        this.shipRepository.save(ship);
    }
}
