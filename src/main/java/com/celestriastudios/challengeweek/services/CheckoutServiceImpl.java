package com.celestriastudios.challengeweek.services;


import com.celestriastudios.challengeweek.dao.ReservationDAO;
import com.celestriastudios.challengeweek.dto.ReservationDTO;
import com.celestriastudios.challengeweek.models.user.Reservation;
import org.springframework.stereotype.Service;

@Service
public class CheckoutServiceImpl implements CheckoutService {
    private final ReservationDAO reservationDAO;

    public CheckoutServiceImpl(ReservationDAO reservationDAO) {
        this.reservationDAO = reservationDAO;
    }

    @Override
    public Reservation checkout(ReservationDTO reservationDTO) {
        return reservationDAO.createReservation(reservationDTO);
    }

}
