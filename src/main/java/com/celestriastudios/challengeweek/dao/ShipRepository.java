package com.celestriastudios.challengeweek.dao;

import com.celestriastudios.challengeweek.models.ship.Ship;
import com.celestriastudios.challengeweek.models.user.CustomUser;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface ShipRepository  extends JpaRepository<Ship, Long> {
    List<Ship> findByCustomUser(CustomUser customUser);
}
