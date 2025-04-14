package com.celestriastudios.challengeweek.dao;

import com.celestriastudios.challengeweek.models.ship.ShipType;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ShipTypeRepository extends JpaRepository<ShipType, Integer> {
}
