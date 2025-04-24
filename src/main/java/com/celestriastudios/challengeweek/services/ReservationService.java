package com.celestriastudios.challengeweek.services;

import com.celestriastudios.challengeweek.dao.*;
import com.celestriastudios.challengeweek.dto.ReservationDTO;
import com.celestriastudios.challengeweek.models.user.CustomUser;
import com.celestriastudios.challengeweek.models.user.PointTransaction;
import com.celestriastudios.challengeweek.models.user.Reservation;
import jakarta.persistence.EntityNotFoundException;
import org.springframework.stereotype.Service;

@Service
public class ReservationService {

    private final ReservationRepository reservationRepository;
    private final ShipRepository shipRepository;
    private final DockRepository dockRepository;
    private final UserService userService;
    private final PointTransactionRepository pointTransactionRepository;
    private final UserRepository userRepository;

    public ReservationService(ReservationRepository reservationRepository,
                              ShipRepository shipRepository,
                              DockRepository dockRepository,
                              UserService userService,
                              PointTransactionRepository pointTransactionRepository,
                              UserRepository userRepository) {

        this.reservationRepository = reservationRepository;
        this.shipRepository = shipRepository;
        this.dockRepository = dockRepository;
        this.userService = userService;
        this.pointTransactionRepository = pointTransactionRepository;
        this.userRepository = userRepository;
    }

    public Reservation toEntity(ReservationDTO dto) {
        var ship = shipRepository.findById(dto.getShipId())
                .orElseThrow(() -> new EntityNotFoundException("Ship niet gevonden"));
        var dock = dockRepository.findById(dto.getDockId())
                .orElseThrow(() -> new EntityNotFoundException("Dock niet gevonden"));
        var user = userService.getCurrentUser();
        return new Reservation(ship, dock, user, dto.getStartTime(), dto.getEndTime(), java.time.LocalDateTime.now());
    }

    public Reservation createReservationAndAward(ReservationDTO dto) {
        Reservation entity = toEntity(dto);
        Reservation saved = reservationRepository.save(entity);

        CustomUser user = userService.getCurrentUser();
        PointTransaction pointTransaction = new PointTransaction(user, 1, "Chewbacca-bonus");
        pointTransactionRepository.save(pointTransaction);

        user.setPoints(user.getPoints() + 1);
        userRepository.save(user);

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
