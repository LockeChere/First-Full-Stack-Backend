package com.celestriastudios.challengeweek.dao;

import com.celestriastudios.challengeweek.models.user.Reservation;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
public class ReservationDAO {
    private ReservationRepository reservationRepository;

    public ReservationDAO(ReservationRepository reservationRepository) {
        this.reservationRepository = reservationRepository;
    }

    public List<Reservation> getAllReservations() {
        List<Reservation> reservations = reservationRepository.findAll();
        return reservations;
    }
}
