package com.celestriastudios.challengeweek.dao;

import com.celestriastudios.challengeweek.dto.ReservationDTO;
import com.celestriastudios.challengeweek.models.Dock;
import com.celestriastudios.challengeweek.models.ship.Ship;
import com.celestriastudios.challengeweek.models.user.CustomUser;
import com.celestriastudios.challengeweek.models.user.Reservation;
import com.celestriastudios.challengeweek.services.UserService;
import jakarta.transaction.Transactional;
import org.springframework.stereotype.Component;

import java.time.LocalDateTime;
import java.util.List;

@Component
public class ReservationDAO {

    private ReservationDTO reservationDTO;
    private ReservationRepository reservationRepository;
    private ShipRepository shipRepository;
    private DockRepository dockRepository;
    private UserService userService;


    public ReservationDAO(ReservationRepository reservationRepository, ShipRepository shipRepository, DockRepository dockRepository, UserService userService) {
        this.reservationRepository = reservationRepository;
        this.shipRepository = shipRepository;
        this.dockRepository = dockRepository;
        this.userService = userService;
    }

    public List<Reservation> getAllReservations() {
        List<Reservation> reservations = reservationRepository.findAll();
        return reservations;
    }

    public Reservation getReservationById(Long id) {
        return reservationRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Reservation not found"));
    }

    public List<Reservation> getReservationsForUser(Long userId) {
        return reservationRepository.findByCustomUserId(userId);
    }

//    public Reservation createReservation(ReservationDTO reservationDTO) {
//        System.out.println("➡️ Start createReservation");
//
//        CustomUser user = userService.getCurrentUser();;
//
//        Ship ship = shipRepository.findById(reservationDTO.getShipId())
//                .orElseThrow(() -> new RuntimeException("Ship not found"));
//
//
//        Dock dock = dockRepository.findById(reservationDTO.getDockId())
//                .orElseThrow(() -> new RuntimeException("Dock not found"));
//
//        boolean isDockReserved = dock.isReserved();
//
//        if (isDockReserved) {
//
//            if (ship.isMilitary()) {
//
//                List<Reservation> existingReservations = reservationRepository
//                        .findByDockIdAndEndTimeAfter(dock.getId(), LocalDateTime.now());
//
//                for (Reservation existing : existingReservations) {
//                    reservationRepository.delete(existing);
//
//                }
//
//            } else {
//                throw new RuntimeException("❌ Dock is already reserved.");
//            }
//        }
//
//        Reservation reservation = new Reservation();
//        reservation.setShip(ship);
//        reservation.setDock(dock);
//        reservation.setStartTime(reservationDTO.getStartTime());
//        reservation.setEndTime(reservationDTO.getEndTime());
//        reservation.setCustomUser(user);
//
//        dock.setIsReserved(true);
//        System.out.println("✅ Dock " + dock.getId() + " status aangepast naar gereserveerd (true)");
//
//        dock.setReservedUntil(reservationDTO.getEndTime());
//
//        Reservation saved = reservationRepository.save(reservation);
//        System.out.println("💾 Reservering opgeslagen met ID: " + saved.getId());
//
//        return saved;
//    }

    public Reservation createReservation(ReservationDTO reservationDTO) {
        System.out.println("➡️ Start createReservation");

        CustomUser user = userService.getCurrentUser();

        Ship ship = shipRepository.findById(reservationDTO.getShipId())
                .orElseThrow(() -> new RuntimeException("❌ Ship not found"));

        System.out.println("Ship ID: " + reservationDTO.getShipId());

        Dock dock = dockRepository.findById(reservationDTO.getDockId())
                .orElseThrow(() -> new RuntimeException("❌ Dock not found"));

        reservationRepository.deleteAllByEndTimeBefore(LocalDateTime.now());

        boolean isDockReserved = !reservationRepository
                .findByDockIdAndEndTimeAfter(dock.getId(), LocalDateTime.now())
                .isEmpty();

        if (isDockReserved) {
            if (ship.isMilitary()) {
                List<Reservation> existingReservations = reservationRepository
                        .findByDockIdAndEndTimeAfter(dock.getId(), LocalDateTime.now());

                for (Reservation existing : existingReservations) {
                    reservationRepository.delete(existing);
                }

            } else {
                throw new RuntimeException("❌ Dock is already reserved.");
            }
        }

        if (!ship.getSize().equals(dock.getSize())) {
            throw new RuntimeException("Ship size does not match this dock size.");
        }

        Reservation reservation = new Reservation();
        System.out.println("Ship object: " + ship);
        reservation.setShip(ship);
        reservation.setDock(dock);
        reservation.setStartTime(reservationDTO.getStartTime());
        reservation.setEndTime(reservationDTO.getEndTime());
        reservation.setCustomUser(user);

        dock.setCurrentShip(ship);
        dockRepository.save(dock);
        Reservation saved = reservationRepository.save(reservation);
        System.out.println("💾 Reservering opgeslagen met ID: " + saved.getId());

        return saved;
    }


    @Transactional
    public void deleteReservation(Long reservationId) {
        Reservation reservation = reservationRepository.findById(reservationId)
                .orElseThrow(() -> new RuntimeException("Reservation not found"));

        reservation.setDock(null);

        reservationRepository.delete(reservation);
    }

    public List<Reservation> getActiveReservationsByDockId(Long dockId) {
        List<Reservation> reservations = reservationRepository.findByDockIdAndEndTimeAfter(dockId, LocalDateTime.now());
        return reservations;
    }



}
