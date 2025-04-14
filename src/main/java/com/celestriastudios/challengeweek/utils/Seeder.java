package com.celestriastudios.challengeweek.utils;

import com.celestriastudios.challengeweek.controllers.AuthController;
import com.celestriastudios.challengeweek.dao.DockRepository;
import com.celestriastudios.challengeweek.dao.ShipRepository;
import com.celestriastudios.challengeweek.dao.ShipTypeRepository;
import com.celestriastudios.challengeweek.dao.UserRepository;
import com.celestriastudios.challengeweek.dto.AuthenticationDTO;
import com.celestriastudios.challengeweek.models.Dock;
import com.celestriastudios.challengeweek.models.ship.Ship;
import com.celestriastudios.challengeweek.models.ship.ShipType;
import org.springframework.context.event.ContextRefreshedEvent;
import org.springframework.context.event.EventListener;
import org.springframework.stereotype.Component;

@Component
public class Seeder {
    private ShipRepository shipRepository;
    private ShipTypeRepository shipTypeRepository;
    private UserRepository userRepository;
    private DockRepository dockRepository;
    private AuthController authController;

    public Seeder(ShipRepository shipRepository, ShipTypeRepository shipTypeRepository, UserRepository userRepository, AuthController authController, DockRepository dockRepository) {
        this.shipRepository = shipRepository;
        this.shipTypeRepository = shipTypeRepository;
        this.userRepository = userRepository;
        this.dockRepository = dockRepository;
        this.authController = authController;
    }

    @EventListener
    public void seed(ContextRefreshedEvent event) {
        AuthenticationDTO customUser = new AuthenticationDTO("bob@mail.nl", "Baba123!", true);
        this.authController.register(customUser);

        ShipType shipType = new ShipType("Cool");
        this.shipTypeRepository.save(shipType);

        Ship ship = new Ship(this.userRepository.findByEmail(customUser.email), "Large", shipType, "image.png", false);
        this.shipRepository.save(ship);

        Dock dock = new Dock("LARGE", false, null, false);
        dockRepository.save(dock);

    }
}
