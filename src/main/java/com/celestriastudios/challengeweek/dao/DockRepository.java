package com.celestriastudios.challengeweek.dao;

import com.celestriastudios.challengeweek.models.Dock;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface DockRepository extends JpaRepository<Dock, Long> {
    Optional<Dock> findById(Long id);
}
