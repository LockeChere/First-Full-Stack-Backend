package com.celestriastudios.challengeweek.controllers;

import com.celestriastudios.challengeweek.dao.DockDAO;
import com.celestriastudios.challengeweek.models.Dock;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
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

    @GetMapping("/dockinformation")
    public ResponseEntity<?> getDockInformation(@RequestParam(required = false) Long id) {
        System.out.println("📡 /dockinformation endpoint wordt benaderd");

        if (id != null) {
            System.out.println("🚀 Endpoint /dockinformation aangeroepen met id: " + id);
            Dock dock = dockDAO.getDockWithReservation(id);
            if (dock != null) {
                System.out.println("✅ Dock gevonden met id: " + dock.getId());
                return ResponseEntity.ok(dock);
            } else {
                System.out.println("❌ Geen dock gevonden met id: " + id);
                return ResponseEntity.notFound().build();
            }
        } else {
            System.out.println("📋 Geen id meegegeven, alle docks worden opgehaald.");
            List<Dock> docks = dockDAO.getAllDocksWithReservations();
            return ResponseEntity.ok(docks);
        }
    }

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

    @PutMapping("/dockinformation/maintenance")
    public ResponseEntity<String> setDockToMaintenance(@RequestParam Long id) {
        System.out.println("📡 /dockinformation/maintenance endpoint wordt benaderd");

        boolean success = dockDAO.setDockToMaintenance(id);

        if (success) {
            return ResponseEntity.ok("Dock " + id + " is succesvol in onderhoud gezet.");
        } else {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body("Dock met id " + id + " niet gevonden of is al in onderhoud.");
        }
    }




}
