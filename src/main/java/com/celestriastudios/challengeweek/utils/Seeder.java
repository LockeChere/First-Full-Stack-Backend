package com.celestriastudios.challengeweek.utils;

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
        CustomUser user1 = new CustomUser("alice@red.com", "password", false, "ROLE_USER", null, redFaction);
        CustomUser user2 = new CustomUser("bob@red.com", "password", true, "ROLE_ADMIN", null, redFaction);
        CustomUser user3 = new CustomUser("carol@blue.com", "password", false, "ROLE_USER", null, blueFaction);
        CustomUser user4 = new CustomUser("dave@green.com", "password", false, "ROLE_USER", null, greenFaction);
        CustomUser user5 = new CustomUser("eve@blue.com", "password", false, "ROLE_USER", null, blueFaction);
        CustomUser user6 = new CustomUser("frank@green.com", "password", false, "ROLE_USER", null, greenFaction);
        userRepository.saveAll(List.of(user1, user2, user3, user4, user5, user6));

        ShipType militaryType = new ShipType("Military");
        ShipType normalType = new ShipType("Normal");
        ShipType coolType = new ShipType("Cool");
        shipTypeRepository.saveAll(List.of(militaryType, normalType, coolType));

        // Lege docks - alleen maintenance of size/toestand ingevuld
        Dock dock1 = new Dock("SMALL", true, null, false);
        Dock dock2 = new Dock("MEDIUM", true, null, false);
        Dock dock3 = new Dock("LARGE", true, null, true);    // bv. ship 3 komt hier, maar dock is under maintenance
        Dock dock4 = new Dock("SMALL", true, null, false);
        Dock dock5 = new Dock("MEDIUM", true, null, false);
        Dock dock6 = new Dock("LARGE", true, null, false);
        Dock dock7 = new Dock("SMALL", false, null, true);   // niet beschikbaar, in onderhoud
        Dock dock8 = new Dock("MEDIUM", false, null, false); // leeg, niet gereserveerd
        Dock dock9 = new Dock("MEDIUM", false, null, false);
        Dock dock10 = new Dock("MEDIUM", false, null, false);
        Dock dock11 = new Dock("MEDIUM", false, null, false);

        dockRepository.saveAll(List.of(dock1, dock2, dock3, dock4, dock5, dock6, dock7, dock8, dock9, dock10, dock11));

        // Schepen koppelen aan users
        Ship ship1 = new Ship(user1, "SMALL", normalType, "img1.png", false, null);
        Ship ship2 = new Ship(user2, "MEDIUM", militaryType, "img2.png", true, null);
        Ship ship3 = new Ship(user3, "LARGE", normalType, "img3.png", false, null);
        Ship ship4 = new Ship(user4, "SMALL", militaryType, "img4.png", true, null);
        Ship ship5 = new Ship(user5, "MEDIUM", normalType, "img5.png", false, null);
        Ship ship6 = new Ship(user6, "LARGE", militaryType, "img6.png", true, null);
        shipRepository.saveAll(List.of(ship1, ship2, ship3, ship4, ship5, ship6));

        // Ships aan users
        //hallo
        user1.setShips(List.of(ship1));
        user2.setShips(List.of(ship2));
        user3.setShips(List.of(ship3));
        user4.setShips(List.of(ship4));
        user5.setShips(List.of(ship5));
        user6.setShips(List.of(ship6));
        userRepository.saveAll(List.of(user1, user2, user3, user4, user5, user6));

        Reservation res1 = new Reservation(ship1, dock1, user1, LocalDateTime.now(), LocalDateTime.now().plusHours(4), LocalDateTime.now());
        Reservation res2 = new Reservation(ship2, dock2, user2, LocalDateTime.now(), LocalDateTime.now().plusDays(2), LocalDateTime.now());
        Reservation res3 = new Reservation(ship3, dock3, user3, LocalDateTime.now(), LocalDateTime.now().plusHours(6), LocalDateTime.now());
        Reservation res4 = new Reservation(ship4, dock4, user4, LocalDateTime.now(), LocalDateTime.now().plusDays(1), LocalDateTime.now());
        Reservation res5 = new Reservation(ship5, dock5, user5, LocalDateTime.now(), LocalDateTime.now().plusDays(3), LocalDateTime.now());
        Reservation res6 = new Reservation(ship6, dock6, user6, LocalDateTime.now(), LocalDateTime.now().plusHours(8), LocalDateTime.now());
        reservationRepository.saveAll(List.of(res1, res2, res3, res4, res5, res6));

        // Reservations koppelen aan users
        user1.setReservations(List.of(res1));
        user2.setReservations(List.of(res2));
        user3.setReservations(List.of(res3));
        user4.setReservations(List.of(res4));
        user5.setReservations(List.of(res5));
        user6.setReservations(List.of(res6));
        userRepository.saveAll(List.of(user1, user2, user3, user4, user5, user6));
    }
}
