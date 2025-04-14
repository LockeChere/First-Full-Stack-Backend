package com.celestriastudios.challengeweek.dao;

import com.celestriastudios.challengeweek.models.user.Faction;
import org.springframework.stereotype.Component;
import java.util.List;

@Component
public class FactionDAO {
    private FactionRepository factionRepository;

    public FactionDAO(FactionRepository factionRepository) {
        this.factionRepository = factionRepository;
    }

    public List<Faction> getAllFactions() {
        List<Faction> factions = factionRepository.findAll();
        return factions;
    }
}
