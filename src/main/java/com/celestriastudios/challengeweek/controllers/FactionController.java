package com.celestriastudios.challengeweek.controllers;

import com.celestriastudios.challengeweek.dao.FactionDAO;
import com.celestriastudios.challengeweek.models.user.Faction;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import java.util.List;

@RestController
@CrossOrigin(origins = "http://localhost:4200")
@RequestMapping("/faction")
public class FactionController {
    private FactionDAO factionDAO;

    public FactionController(FactionDAO factionDAO) {
        this.factionDAO = factionDAO;
    }

    @GetMapping
    public ResponseEntity<List<Faction>> getAllFactions() {
        List<Faction> factions = factionDAO.getAllFactions();
        return ResponseEntity.ok(factions);
    }

    //faction creeeren voor de user (GEBRUIK getcustomuser uit de userservice)
}
