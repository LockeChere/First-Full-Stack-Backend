package com.celestriastudios.challengeweek.dao;

import com.celestriastudios.challengeweek.models.Dock;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Optional;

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

    public Dock getDockById(Long id) {
        return dockRepository.findById(id).orElse(null);
    }

    public Dock setMaintenance(Long id, boolean maintenance) {
        Optional<Dock> dock = dockRepository.findById(id);
        if (dock.isPresent()) {
            Dock existingDock = dock.get();
            existingDock.setMaintenance(maintenance);
            this.dockRepository.save(existingDock);
        }
        return dock.get();
    }

    public Dock releaseDock(Dock dock) {
        Optional<Dock> dockOptional = dockRepository.findById(dock.getId());
        if (dockOptional.isPresent()) {
            Dock releaseDock = dockOptional.get();
            releaseDock.isReserved();
            this.dockRepository.save(releaseDock);
        }
        return dock;
    }

}
