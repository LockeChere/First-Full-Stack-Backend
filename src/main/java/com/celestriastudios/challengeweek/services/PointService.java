package com.celestriastudios.challengeweek.services;

import com.celestriastudios.challengeweek.dao.PointTransactionRepository;
import com.celestriastudios.challengeweek.dao.UserRepository;
import com.celestriastudios.challengeweek.models.user.CustomUser;
import com.celestriastudios.challengeweek.models.user.PointTransaction;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class PointService {

    private final PointTransactionRepository pointTransactionRepository;
    private final UserRepository userRepository;
    private final UserService userService;

    public PointService(PointTransactionRepository pointTransactionRepository, UserRepository userRepository, UserService userService) {
        this.pointTransactionRepository = pointTransactionRepository;
        this.userRepository = userRepository;
        this.userService = userService;
    }

    public void awardChewbaccaPoint() {
        CustomUser user = userService.getCurrentUser();

        PointTransaction pointTransaction = new PointTransaction(user, 1, "Chewbacca-bonus");
        pointTransactionRepository.save(pointTransaction);

        user.setPoints(user.getPoints() + 1);
        userRepository.save(user);
    }

    public List<PointTransaction> getMyPointsHistory() {
        return pointTransactionRepository.findByUserOrderByCreatedAtDesc(userService.getCurrentUser());
    }
}
