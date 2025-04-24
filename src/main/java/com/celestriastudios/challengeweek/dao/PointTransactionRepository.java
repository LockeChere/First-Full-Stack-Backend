package com.celestriastudios.challengeweek.dao;

import com.celestriastudios.challengeweek.models.user.PointTransaction;
import com.celestriastudios.challengeweek.models.user.CustomUser;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface PointTransactionRepository extends JpaRepository<PointTransaction, Long> {
    List<PointTransaction> findByUserOrderByCreatedAtDesc(CustomUser user);
}
