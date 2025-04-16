package com.celestriastudios.challengeweek.dao;

import com.celestriastudios.challengeweek.models.user.CustomUser;
import com.celestriastudios.challengeweek.models.user.Faction;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface FactionRepository extends JpaRepository<Faction, Long> {
    Faction findByCustomUser(CustomUser customUser);
}
