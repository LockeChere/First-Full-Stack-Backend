package com.celestriastudios.challengeweek.utils;

import org.springframework.security.crypto.password.PasswordEncoder;
import com.celestriastudios.challengeweek.controllers.AuthController;
import com.celestriastudios.challengeweek.dao.*;
import com.celestriastudios.challengeweek.dto.AuthenticationDTO;
import com.celestriastudios.challengeweek.models.Dock;
import com.celestriastudios.challengeweek.models.ship.Ship;
import com.celestriastudios.challengeweek.models.ship.ShipType;
import com.celestriastudios.challengeweek.models.user.CustomUser;
import com.celestriastudios.challengeweek.models.user.Faction;
import com.celestriastudios.challengeweek.models.user.Reservation;
import org.springframework.context.event.ContextRefreshedEvent;
import org.springframework.context.event.EventListener;
import org.springframework.stereotype.Component;

import java.time.LocalDateTime;
import java.util.List;

@Component
public class Seeder {
    private ShipRepository shipRepository;
    private ShipTypeRepository shipTypeRepository;
    private UserRepository userRepository;
    private DockRepository dockRepository;
    private AuthController authController;
    private FactionRepository factionRepository;
    private ReservationRepository reservationRepository;

    public Seeder(ShipRepository shipRepository, ShipTypeRepository shipTypeRepository, UserRepository userRepository, DockRepository dockRepository, AuthController authController, FactionRepository factionRepository, ReservationRepository reservationRepository) {
        this.shipRepository = shipRepository;
        this.shipTypeRepository = shipTypeRepository;
        this.userRepository = userRepository;
        this.dockRepository = dockRepository;
        this.authController = authController;
        this.factionRepository = factionRepository;
        this.reservationRepository = reservationRepository;
    }

    @EventListener
    public void seed(ContextRefreshedEvent event) {
        System.out.println("🚢 Seeder is running...");
        AuthenticationDTO customUser = new AuthenticationDTO("bob@mail.nl", "Baba123!", true);
        this.authController.register(customUser);

        Faction redFaction = new Faction("Red Faction");
        Faction blueFaction = new Faction("Blue Faction");
        Faction greenFaction = new Faction("Green Faction");
        factionRepository.saveAll(List.of(redFaction, blueFaction, greenFaction));

        // Users
        CustomUser user1 = userRepository.findByEmail("user@testemail.com");  // user1
        CustomUser user2 = userRepository.findByEmail("admin@testemail.com");  // user2

        if (user1 == null || user2 == null) {
            throw new RuntimeException("Required users not found in the database.");
        }
        ShipType militaryType = new ShipType("Military");
        ShipType normalType = new ShipType("Normal");
        ShipType coolType = new ShipType("Cool");
        shipTypeRepository.saveAll(List.of(militaryType, normalType, coolType));

        Dock dock1 = new Dock("SMALL", false); // vrij
        Dock dock2 = new Dock("MEDIUM", true); // maintenance
        Dock dock3 = new Dock("LARGE", false);
        Dock dock4 = new Dock("SMALL", true);
        Dock dock5 = new Dock("MEDIUM", false);
        Dock dock6 = new Dock("LARGE", true);
        Dock dock7 = new Dock("SMALL", false);
        Dock dock8 = new Dock("MEDIUM", false);
        Dock dock9 = new Dock("LARGE", false);
        Dock dock10 = new Dock("MEDIUM", true);
        Dock dock11 = new Dock("SMALL", false);
        Dock dock12 = new Dock("MEDIUM", false);
        dockRepository.saveAll(List.of(dock1, dock2, dock3, dock4, dock5, dock6, dock7, dock8, dock9, dock10, dock11, dock12));


// Ships gebruiker 1
        Ship user1ship1 = new Ship(user1, "SMALL", normalType, "user1-ship1.png", false, null);
        if (user1ship1 == null || dock1 == null || user1 == null) {
            System.out.println("Er is een fout met de entiteiten!");
        }

        Ship user1ship2 = new Ship(user1, "MEDIUM", normalType, "user1-ship2.png", false, null);
        Ship user1ship3 = new Ship(user1, "LARGE", coolType, "user1-ship3.png", false, null);

// Ships gebruiker 2
        Ship user2ship1 = new Ship(user2, "MEDIUM", normalType, "user2-ship1.png", true, null); // gevaarlijk
        Ship user2ship2 = new Ship(user2, "LARGE", militaryType, "user2-ship2.png", false, null);
        shipRepository.saveAll(List.of(user1ship1, user1ship2, user1ship3, user2ship1, user2ship2));


// Reserveringen voor gebruiker 1
        Reservation res1 = new Reservation(user1ship1, dock1, user1, LocalDateTime.now().minusHours(1), LocalDateTime.now().plusHours(5), LocalDateTime.now());
        Reservation res2 = new Reservation(user1ship2, dock5, user1, LocalDateTime.now(), LocalDateTime.now().plusDays(1), LocalDateTime.now());

// Reservering voor gebruiker 2
        Reservation res3 = new Reservation(user2ship2, dock3, user2, LocalDateTime.now().minusHours(3), LocalDateTime.now().plusHours(8), LocalDateTime.now());
        reservationRepository.saveAll(List.of(res1, res2, res3));


        // Koppel reserveringen aan users
        user1.setReservations(List.of(res1));
        user2.setReservations(List.of(res2));
        userRepository.saveAll(List.of(user1, user2));
    }
}
