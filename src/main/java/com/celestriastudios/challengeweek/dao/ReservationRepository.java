package com.celestriastudios.challengeweek.dao;


import com.celestriastudios.challengeweek.models.user.Reservation;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ReservationRepository extends JpaRepository<Reservation, Long> {
    List<Reservation> findByCustomUserId(Long userId);
    List<Reservation> findByCustomUserEmail(String email);
    Reservation findByDockId(Long dockId);
}
