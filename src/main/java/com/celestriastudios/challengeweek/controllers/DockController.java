package com.celestriastudios.challengeweek.controllers;

import com.celestriastudios.challengeweek.dao.DockDAO;
import com.celestriastudios.challengeweek.models.Dock;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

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




}
