package com.celestriastudios.challengeweek.controllers;

import com.celestriastudios.challengeweek.dao.ReservationDAO;
import com.celestriastudios.challengeweek.models.user.Reservation;
import com.celestriastudios.challengeweek.services.ReservationService;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController("/reservation")
public class ReservationController {
    private final ReservationService reservationService;
    private ReservationDAO reservationDAO;

    public ReservationController(ReservationDAO reservationDAO, ReservationService reservationService) {
        this.reservationDAO = reservationDAO;
        this.reservationService = reservationService;
    }

    //get all reservations

    //DIT IS ALLEEN VOOR TESTEN
    @GetMapping
    public ResponseEntity<List<Reservation>> getAllProducts() {
        List<Reservation> reservations = reservationDAO.getAllReservations();
        return ResponseEntity.ok(reservations);
    }

    //get reservations for user specifically
    public List<Reservation> getOrdersForLoggedUser() {
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        String currentUserEmail = authentication.getName();

        return reservationService.getOrdersByEmail(currentUserEmail);
    }


}
