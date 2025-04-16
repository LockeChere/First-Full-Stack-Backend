package com.celestriastudios.challengeweek.dao;

import com.celestriastudios.challengeweek.models.user.CustomUser;
import com.celestriastudios.challengeweek.models.user.Faction;
import com.celestriastudios.challengeweek.services.UserService;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Component;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;
import java.util.Optional;

@Component
public class FactionDAO {
    private FactionRepository factionRepository;
    private UserService userService;

    public FactionDAO(FactionRepository factionRepository, UserService userService) {
        this.factionRepository = factionRepository;
        this.userService = userService;
    }

    public List<Faction> getAllFactions() {
        List<Faction> factions = factionRepository.findAll();
        return factions;
    }


}
