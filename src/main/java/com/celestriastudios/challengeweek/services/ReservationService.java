package com.celestriastudios.challengeweek.services;

import com.celestriastudios.challengeweek.dao.ReservationDAO;
import com.celestriastudios.challengeweek.dao.ReservationRepository;
import com.celestriastudios.challengeweek.models.user.Reservation;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class ReservationService {
    private ReservationDAO reservationDAO;
    private ReservationRepository reservationRepository;

    public ReservationService(ReservationDAO reservationDAO, ReservationRepository reservationRepository) {
        this.reservationDAO = reservationDAO;
        this.reservationRepository = reservationRepository;
    }

    public List<Reservation> getOrdersByEmail(String email) {
        return reservationRepository.findByCustomUserEmail(email);
    }

    public boolean isReservationOwner(Long reservationId, String userEmail) {
        return reservationRepository.findById(reservationId)
                .map(reservation -> reservation.getCustomUser().getEmail().equals(userEmail))
                .orElse(false);
    }

}
