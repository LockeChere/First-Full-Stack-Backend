package com.celestriastudios.challengeweek.controllers;

import com.celestriastudios.challengeweek.dao.ReservationDAO;
import com.celestriastudios.challengeweek.dto.ReservationDTO;
import com.celestriastudios.challengeweek.models.user.Reservation;
import com.celestriastudios.challengeweek.services.ReservationService;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@CrossOrigin(origins = "http://localhost:4200")
@RequestMapping("/reservation")
public class ReservationController {
    private final ReservationService reservationService;
    private ReservationDAO reservationDAO;

    public ReservationController(ReservationDAO reservationDAO, ReservationService reservationService) {
        this.reservationDAO = reservationDAO;
        this.reservationService = reservationService;
    }

    @PreAuthorize("hasAuthority('ADMIN')")
    @GetMapping("/all")
    public ResponseEntity<List<Reservation>> getAllReservations() {
        List<Reservation> reservations = reservationDAO.getAllReservations();
        return ResponseEntity.ok(reservations);
    }

    @GetMapping("/my-reservation")
    public List<Reservation> getReservationsForLoggedUser() {
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        String currentUserEmail = authentication.getName();
        return reservationService.getOrdersByEmail(currentUserEmail);
    }

    @PostMapping("/create-reservation")
    public ResponseEntity<String> createReservation(@RequestBody ReservationDTO reservationDTO){
        System.out.println("Received ReservationDTO: " + reservationDTO);
        this.reservationDAO.createReservation(reservationDTO);
        return ResponseEntity.noContent().build();
    }

    @DeleteMapping("/cancel/{id}")
    public ResponseEntity<?> cancelReservationForUser(@PathVariable Long id) {
        reservationDAO.deleteReservation(id);
        return ResponseEntity.ok("Reservering verwijderd.");
    }

    //delete reservation voor admins


    @GetMapping("/active/dock/{id}")
    public ResponseEntity<List<Reservation>> getActiveReservationByDockID(@PathVariable Long id) {
        List<Reservation> reservations = reservationDAO.getActiveReservationsByDockId(id);
        return ResponseEntity.ok(reservations);
    }

}
