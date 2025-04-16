package com.celestriastudios.challengeweek.dao;

import com.celestriastudios.challengeweek.config.JWTUtil;
import com.celestriastudios.challengeweek.models.user.CustomUser;
import com.celestriastudios.challengeweek.models.user.Faction;
import com.celestriastudios.challengeweek.services.UserService;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Component;
import org.springframework.web.server.ResponseStatusException;

import java.util.Optional;

@Component
public class UserDAO {
    private UserRepository userRepository;
    private FactionRepository factionRepository;
    private UserService userService;

    public UserDAO(UserService userService, FactionRepository factionRepository, UserRepository userRepository) {
        this.userService = userService;
        this.factionRepository = factionRepository;
        this.userRepository = userRepository;
    }

    public void setCurrentUserFaction(long id) {
        CustomUser currentUser = userService.getCurrentUser();
        Optional<Faction> requestedFaction = this.factionRepository.findById(id);
        if (requestedFaction.isPresent()) {
            currentUser.setFaction(requestedFaction.get());
            this.userRepository.save(currentUser);
        }
        else {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Faction not found");
        }
    }

    public Faction getMyFaction() {
        CustomUser currentUser = userService.getCurrentUser();
        return  currentUser.getFaction();
    }
}
