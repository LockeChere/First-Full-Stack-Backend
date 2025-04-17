package com.celestriastudios.challengeweek.dao;

import com.celestriastudios.challengeweek.dto.ShipDTO;
import com.celestriastudios.challengeweek.models.ship.ShipType;
import com.celestriastudios.challengeweek.models.user.CustomUser;
import com.celestriastudios.challengeweek.services.UserService;
import org.springframework.stereotype.Component;
import com.celestriastudios.challengeweek.models.ship.Ship;
import java.util.List;

@Component
public class ShipDAO {
    private ShipRepository shipRepository;
    private ShipTypeRepository shipTypeRepository;
    private UserService userService;

    public ShipDAO(ShipRepository shipRepository, ShipTypeRepository shipTypeRepository, UserService userService) {
        this.shipRepository = shipRepository;
        this.shipTypeRepository = shipTypeRepository;
        this.userService = userService;
    }

    public List<Ship> getAllShips() {
        List<Ship> ships = shipRepository.findAll();
        return ships;
    }

    public List<Ship> getMyShips() {
        CustomUser currentUser = userService.getCurrentUser();
        return shipRepository.findByCustomUser(currentUser);
    }

    public void createShip(ShipDTO shipDTO) {
        CustomUser user = userService.getCurrentUser();
        ShipType shipType = shipTypeRepository.findById(shipDTO.shipTypeId)
                .orElseThrow(() -> new RuntimeException("ShipType not found"));
        System.out.println("Create ship called: " + shipType.getType());
        Ship createdShip = new Ship(
                user,
                shipDTO.getSize(),
                shipType,
                shipDTO.getImgUrl(),
                shipDTO.carryingDangerous
        );
        createdShip.setCustomUser(user);
        shipRepository.save(createdShip);
    }
}
