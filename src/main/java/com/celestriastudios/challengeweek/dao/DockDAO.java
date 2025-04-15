package com.celestriastudios.challengeweek.dao;

import com.celestriastudios.challengeweek.models.Dock;
import com.celestriastudios.challengeweek.models.ship.Ship;
import com.celestriastudios.challengeweek.models.user.CustomUser;
import com.celestriastudios.challengeweek.models.user.Reservation;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Optional;

@Component
public class DockDAO {
    private DockRepository dockRepository;
    private ReservationRepository reservationRepository;

    public DockDAO(DockRepository dockRepository, ReservationRepository reservationRepository) {
        this.dockRepository = dockRepository;
        this.reservationRepository = reservationRepository;
    }

    public List<Dock> getAllDocks() {
        List<Dock> docks = dockRepository.findAll();
        return docks;
    }

    public Dock getDockById(Long id) {
        return dockRepository.findById(id).orElse(null);
    }

    public Dock setMaintenance(Long id, boolean maintenance) {
        Optional<Dock> dock = dockRepository.findById(id);
        if (dock.isPresent()) {
            Dock existingDock = dock.get();
            existingDock.setMaintenance(maintenance);
            this.dockRepository.save(existingDock);
        }
        return dock.get();
    }

    public boolean releaseDock(Long dockId) {
        Optional<Dock> dockOptional = dockRepository.findById(dockId);

        if (dockOptional.isPresent()) {
            Dock dock = dockOptional.get();
            if (dock.isReserved()) {
                Reservation reservation = reservationRepository.findByDockId(dockId);
                if (reservation != null) {
                    reservationRepository.delete(reservation);
//                    System.out.println("Reservering voor dock " + dockId + " is verwijderd.");
                }

                dock.setIsReserved(false);
                dockRepository.save(dock);
//                System.out.println("Dock " + dockId + " is nu vrij.");
                return true;
            } else {
//                System.out.println("Dock " + dockId + " was al niet gereserveerd.");
                return false;
            }
        }
        return false;
    }


    public Dock getDockWithReservation(Long id) {
        System.out.println("🔍 Dock ophalen met id: " + id);

        Optional<Dock> dock = dockRepository.findById(id);
        if (dock.isPresent()) {
            Dock existingDock = dock.get();
            Reservation reservation = reservationRepository.findByDockId(id);
            if (reservation != null) {
                Ship ship = reservation.getShip();
                CustomUser customer = reservation.getCustomUser();
                if (customer != null) {
                    System.out.println("👤 Gereserveerd door klant: " + customer.getId());
                }
                if (ship != null) {
                    System.out.println("🚢 Schip ID: " + ship.getId());
                }
            } else {
                System.out.println("ℹ️ Geen reserving gevonden voor dock " + id);
            }
            return existingDock;
        }
        return null;
    }

    public List<Dock> getAllDocksWithReservations() {
        List<Dock> docks = dockRepository.findAll();

        for (Dock dock : docks) {
            Reservation reservation = reservationRepository.findByDockId(dock.getId());
            if (reservation != null) {
                Ship ship = reservation.getShip();
                CustomUser user = reservation.getCustomUser();
                dock.setShip(ship);
            }
        }
        return docks;
    }

    public boolean setDockToMaintenance(Long dockId) {
        Optional<Dock> dockOptional = dockRepository.findById(dockId);
        if (dockOptional.isPresent()) {
            Dock dock = dockOptional.get();

            if (dock.isMaintenance()) {
                System.out.println("Dock " + dockId + " is al in onderhoud.");
                return false;
            }
            dock.setMaintenance(true);
            if (dock.isReserved()) {
                Reservation reservation = reservationRepository.findByDockId(dockId);
                if (reservation != null) {
                    reservationRepository.delete(reservation);
                    System.out.println("Reservering voor dock " + dockId + " is verwijderd vanwege onderhoud.");
                }
            }
            dockRepository.save(dock);
//            System.out.println("Dock " + dockId + " is succesvol in onderhoud gezet.");
            return true;
        }
        return false;
    }



}
