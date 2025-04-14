package com.celestriastudios.challengeweek.dao;

import com.celestriastudios.challengeweek.models.Ship;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ShipRepository  extends JpaRepository<Ship, Integer> {
}
