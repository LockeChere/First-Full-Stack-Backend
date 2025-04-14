package com.celestriastudios.challengeweek.dao;


import com.celestriastudios.challengeweek.models.user.Reservation;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ReservationRepository extends JpaRepository<Reservation, Long> {
}
