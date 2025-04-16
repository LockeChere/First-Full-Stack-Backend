package com.celestriastudios.challengeweek.dao;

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

    public UserDAO(FactionRepository factionRepository, UserRepository userRepository, UserService userService) {
        this.factionRepository = factionRepository;
        this.userRepository = userRepository;
        this.userService = userService;
    }

    public void setCurrentUserFaction(long id) {
        CustomUser currentUser = userService.getCurrentUser();
        Optional<Faction> requestedFaction = this.factionRepository.findById(id);
        if (requestedFaction.isPresent()) {
            currentUser.setFaction(requestedFaction.get());
        }
        else {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Faction not found");
        }
    }
}
