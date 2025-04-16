package com.celestriastudios.challengeweek.controllers;

import com.celestriastudios.challengeweek.dao.DockDAO;
import com.celestriastudios.challengeweek.models.Dock;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@CrossOrigin(origins = "http://localhost:4200")
@RequestMapping("/docks")
public class DockController {
    private DockDAO dockDAO;

    public DockController(DockDAO dockDAO) {
        this.dockDAO = dockDAO;
    }

    @GetMapping
    public ResponseEntity<List<Dock>> getAllDocks() {
        List<Dock> docks = dockDAO.getAllDocks();
        return ResponseEntity.ok(docks);
    }

    @PreAuthorize("hasAuthority('ADMIN')")
    @GetMapping("/all-docks")
    public ResponseEntity<?> getDockInformation(@RequestParam(required = false) Long id) {

        if (id != null) {
            Dock dock = dockDAO.getDockWithReservation(id);
            if (dock != null) {
                return ResponseEntity.ok(dock);
            } else {
                return ResponseEntity.notFound().build();
            }
        } else {
            List<Dock> docks = dockDAO.getAllDocksWithReservations();
            return ResponseEntity.ok(docks);
        }
    }

    @PreAuthorize("hasAuthority('ADMIN')")
    @DeleteMapping("/release-dock")
    public ResponseEntity<String> releaseDock(@RequestParam Long id) {
        boolean success = dockDAO.releaseDock(id);

        if (success) {
            return ResponseEntity.ok("Dock " + id + " is succesfully released.");
        } else {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body("Dock with the " + id + " is not found or was already free.");
        }
    }

    @PreAuthorize("hasAuthority('ADMIN')")
    @PutMapping("/on-maintenance")
    public ResponseEntity<String> setDockToMaintenance(@RequestParam Long id) {
        boolean success = dockDAO.setDockToMaintenance(id);

        if (success) {
            return ResponseEntity.ok("Dock " + id + " has been successfully put on maintenance.");
        } else {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body("Dock with the " + id + " not found or is already on maintenance.");
        }
    }

//    @PreAuthorize("hasAuthority('ADMIN')")
//    @PatchMapping("/parking-allowed")
//    public ResponseEntity<String> canShipParkWithDangerousGoods(@RequestParam Long dockId) {
//        boolean canPark = dockDAO.canParkWithDangerousGoods(dockId);
//
//        if (canPark) {
//            return ResponseEntity.ok("Ship with dangerous goods can park at dock " + dockId + ".");
//        } else {
//            return ResponseEntity.status(HttpStatus.FORBIDDEN).body("Cannot park due to reserved adjacent docks.");
//        }
//    }
//
//    @PreAuthorize("hasAuthority('ADMIN')")
//    @GetMapping("/parking-allowed-normal")
//    public ResponseEntity<String> canNormalShipPark(@RequestParam Long dockId) {
//        boolean canPark = dockDAO.canParkNormalShip(dockId);
//        if (canPark) {
//            return ResponseEntity.ok("Normal ship can park at dock " + dockId + ".");
//        } else {
//            return ResponseEntity.status(HttpStatus.FORBIDDEN).body("Cannot park next to dangerous goods.");
//        }
//    }


}
