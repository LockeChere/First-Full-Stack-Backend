package com.celestriastudios.challengeweek.dao;

import com.celestriastudios.challengeweek.models.Dock;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
public class DockDAO {
    private DockRepository dockRepository;

    public DockDAO(DockRepository dockRepository) {
        this.dockRepository = dockRepository;
    }

    public List<Dock> getAllDocks() {
        List<Dock> docks = dockRepository.findAll();
        return docks;
    }
}
