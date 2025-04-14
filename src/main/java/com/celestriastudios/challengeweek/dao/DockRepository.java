package com.celestriastudios.challengeweek.dao;

import com.celestriastudios.challengeweek.models.Dock;
import org.springframework.data.jpa.repository.JpaRepository;

public interface DockRepository extends JpaRepository<Dock, Long> {
}
