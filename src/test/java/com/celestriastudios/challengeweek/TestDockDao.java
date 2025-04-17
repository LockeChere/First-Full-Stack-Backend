package com.celestriastudios.challengeweek;

import static org.hamcrest.MatcherAssert.assertThat;
import static org.hamcrest.Matchers.is;
import static org.mockito.Mockito.*;

import java.util.Optional;

import com.celestriastudios.challengeweek.dao.DockDAO;
import com.celestriastudios.challengeweek.dao.DockRepository;
import com.celestriastudios.challengeweek.dao.ReservationRepository;
import com.celestriastudios.challengeweek.models.Dock;
import com.celestriastudios.challengeweek.models.user.Reservation;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

@ExtendWith(MockitoExtension.class)
public class TestDockDao {

    @Mock
    private DockRepository dockRepository;
    @Mock
    private ReservationRepository reservationRepository;

    @Test
    public void should_release_dock_when_reservation_exists() {
        // arrange
        DockDAO dockDAO = new DockDAO(dockRepository, reservationRepository);
        long dockId = 1;
        Dock dock = new Dock();
        Reservation reservation = new Reservation();

        when(dockRepository.findById(dockId)).thenReturn(Optional.of(dock));
        when(reservationRepository.findByDockId(dockId)).thenReturn(reservation);

        // act
        boolean actual = dockDAO.releaseDock(dockId);

        // assert
        assertThat(actual, is(true));
    }
    @Test
    public void should_not_release_dock_when_no_reservation() {
        // arrange
        DockDAO dockDAO = new DockDAO(dockRepository, reservationRepository);
        long dockId = 1;
        Dock dock = new Dock();

        when(dockRepository.findById(dockId)).thenReturn(Optional.of(dock));
        when(reservationRepository.findByDockId(dockId)).thenReturn(null);

        // act
        boolean actual = dockDAO.releaseDock(dockId);

        // assert
        assertThat(actual, is(false));
    }
}
