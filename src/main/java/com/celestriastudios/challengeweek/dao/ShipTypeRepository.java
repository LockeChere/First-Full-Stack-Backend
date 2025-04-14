package com.celestriastudios.challengeweek.dao;

import com.celestriastudios.challengeweek.models.ship.ShipType;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ShipTypeRepository extends JpaRepository<ShipType, Integer> {
}
