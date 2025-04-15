package com.celestriastudios.challengeweek.controllers;

import com.celestriastudios.challengeweek.dao.DockDAO;
import com.celestriastudios.challengeweek.models.Dock;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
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

    @GetMapping("/dockinformation")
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
//    @PreAuthorize("hasAuthority('ADMIN')")
    //DAN STAAT HET ER ALVAST
    @DeleteMapping("/dockinformation")
    public ResponseEntity<String> releaseDock(@RequestParam Long id) {
        System.out.println("📡 /dockinformation releaseDock endpoint wordt benaderd");
        boolean success = dockDAO.releaseDock(id);
        if (success) {
            return ResponseEntity.ok("Dock " + id + " is succesvol vrijgemaakt.");
        } else {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body("Dock met id " + id + " niet gevonden of was al vrij.");
        }
    }

//    @PreAuthorize("hasAuthority('ADMIN')")
    //DAN STAAT HET ER ALVAST
    @PutMapping("/dockinformation/maintenance")
    public ResponseEntity<String> setDockToMaintenance(@RequestParam Long id) {
        boolean success = dockDAO.setDockToMaintenance(id);
        if (success) {
            return ResponseEntity.ok("Dock " + id + " is succesvol in onderhoud gezet.");
        } else {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body("Dock met id " + id + " niet gevonden of is al in onderhoud.");
        }
    }






}
