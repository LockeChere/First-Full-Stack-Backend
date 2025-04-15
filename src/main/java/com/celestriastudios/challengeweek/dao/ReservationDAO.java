package com.celestriastudios.challengeweek.dao;

import com.celestriastudios.challengeweek.dto.ReservationDTO;
import com.celestriastudios.challengeweek.models.Dock;
import com.celestriastudios.challengeweek.models.ship.Ship;
import com.celestriastudios.challengeweek.models.user.CustomUser;
import com.celestriastudios.challengeweek.models.user.Reservation;
import jakarta.transaction.Transactional;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Component;
import java.util.List;

@Component
public class ReservationDAO {

    private ReservationDTO reservationDTO;
    private ReservationRepository reservationRepository;
    private UserRepository userRepository;
    private ShipRepository shipRepository;
    private DockRepository dockRepository;

    public ReservationDAO(ReservationRepository reservationRepository, UserRepository userRepository, ShipRepository shipRepository, DockRepository dockRepository) {
        this.reservationRepository = reservationRepository;
        this.userRepository = userRepository;
        this.shipRepository = shipRepository;
        this.dockRepository = dockRepository;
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

    public Reservation createReservation(ReservationDTO reservationDTO) {
        UserDetails currentUser = (UserDetails) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
        String email = currentUser.getUsername();

        CustomUser user = this.userRepository.findByEmail(email);
        if (user == null) {
            System.out.println("❌ Geen gebruiker gevonden met email: " + email);
            throw new RuntimeException("User not found");
        }

        Ship ship = shipRepository.findById(reservationDTO.getShipId())
                .orElseThrow(() -> new RuntimeException("Ship not found"));

        Dock dock = dockRepository.findById(reservationDTO.getDockId())
                .orElseThrow(() -> new RuntimeException("Dock not found"));

        Reservation reservation = new Reservation();
        reservation.setShip(ship);
        reservation.setDock(dock);
        reservation.setStartTime(reservationDTO.getStartTime());
        reservation.setEndTime(reservationDTO.getEndTime());
        reservation.setCustomUser(user);

        dock.setIsReserved(true);

        return reservationRepository.save(reservation);
    }

    @Transactional
    public void deleteReservation(Long reservationId) {
        Reservation reservation = reservationRepository.findById(reservationId)
                .orElseThrow(() -> new RuntimeException("Reservation not found"));

        Dock dock = reservation.getDock();
        if (dock != null) {
            dock.setReservedUntil(null);
        }
        dock.setIsReserved(false);
        reservation.setDock(null);
        reservationRepository.delete(reservation);
    }


}
