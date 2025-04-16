package com.celestriastudios.challengeweek.services;

import com.celestriastudios.challengeweek.dto.ReservationDTO;
import com.celestriastudios.challengeweek.models.user.Reservation;

public interface CheckoutService {
    Reservation checkout(ReservationDTO reservationDTO);
}
