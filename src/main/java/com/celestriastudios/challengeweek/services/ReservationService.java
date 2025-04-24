package com.celestriastudios.challengeweek.services;

import com.celestriastudios.challengeweek.dao.ReservationRepository;
import com.celestriastudios.challengeweek.dao.ShipRepository;
import com.celestriastudios.challengeweek.dao.DockRepository;
import com.celestriastudios.challengeweek.dto.ReservationDTO;
import com.celestriastudios.challengeweek.models.user.Reservation;
import jakarta.persistence.EntityNotFoundException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class ReservationService {

    private final ReservationRepository reservationRepository;
    private final ShipRepository shipRepository;
    private final DockRepository dockRepository;
    private final PointService pointService;
    private final UserService userService;

    public ReservationService(ReservationRepository reservationRepository,
                              ShipRepository shipRepository,
                              DockRepository dockRepository,
                              PointService pointService,
                              UserService userService) {

        this.reservationRepository = reservationRepository;
        this.shipRepository = shipRepository;
        this.dockRepository = dockRepository;
        this.pointService = pointService;
        this.userService = userService;
    }

    public Reservation toEntity(ReservationDTO dto) {
        var ship = shipRepository.findById(dto.getShipId())
                .orElseThrow(() -> new EntityNotFoundException("Ship niet gevonden"));
        var dock = dockRepository.findById(dto.getDockId())
                .orElseThrow(() -> new EntityNotFoundException("Dock niet gevonden"));
        var user = userService.getCurrentUser();
        return new Reservation(ship, dock, user, dto.getStartTime(), dto.getEndTime(), java.time.LocalDateTime.now());
    }

    @Transactional
    public Reservation createReservationAndAward(ReservationDTO dto) {
        Reservation entity = toEntity(dto);
        Reservation saved = reservationRepository.save(entity);
        pointService.awardChewbaccaPoint();
        return saved;
    }

    public java.util.List<Reservation> getOrdersByEmail(String email) {
        return reservationRepository.findByCustomUserEmail(email);
    }

    public boolean isReservationOwner(Long reservationId, String userEmail) {
        return reservationRepository.findById(reservationId)
                .map(reservation -> reservation.getCustomUser().getEmail().equals(userEmail))
                .orElse(false);
    }
}
