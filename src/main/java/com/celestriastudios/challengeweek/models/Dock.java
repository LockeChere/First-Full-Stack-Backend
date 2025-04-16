package com.celestriastudios.challengeweek.models;

import com.celestriastudios.challengeweek.models.ship.Ship;
import com.fasterxml.jackson.annotation.JsonManagedReference;
import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
public class Dock {
    @Id
    @GeneratedValue
    private long id;

    private String size;

    private boolean isReserved;

    private LocalDateTime reservedUntil;

    private boolean maintenance;

    @OneToOne(cascade = CascadeType.ALL)
    @JoinColumn(name = "ship_id", referencedColumnName = "id", nullable = true)
    @JsonManagedReference
    private Ship ship;

    public Dock(String size, boolean isReserved, LocalDateTime reservedUntil, boolean maintenance, Ship ship) {
        this.size = size;
        this.isReserved = reservedUntil != null &&
                (reservedUntil.isAfter(LocalDateTime.now()) || reservedUntil.isEqual(LocalDateTime.now()));
        this.reservedUntil = reservedUntil;
        this.maintenance = maintenance;
        this.ship = ship;
    }

    public Dock(String size, boolean isReserved, LocalDateTime reservedUntil, boolean maintenance) {
        this.size = size;
        this.isReserved = reservedUntil != null &&
                (reservedUntil.isAfter(LocalDateTime.now()) || reservedUntil.isEqual(LocalDateTime.now()));
        this.reservedUntil = reservedUntil;
        this.maintenance = maintenance;
    }

    public Dock() {
    }


    public long getId() {
        return id;
    }

    public void setId(long id) {
        this.id = id;
    }

    public String getSize() {
        return size;
    }

    public void setSize(String size) {
        this.size = size;
    }

    public Ship getShip() {
        return ship;
    }

    public void setShip(Ship ship) {
        this.ship = ship;
    }


//    public boolean isReserved() {
//        if (reservedUntil != null) {
//            return reservedUntil.isAfter(LocalDateTime.now()) || reservedUntil.isEqual(LocalDateTime.now());
//        }
//        return false;
//    }

    public boolean isReserved() {
        return isReserved;
    }

    public void setIsReserved(boolean reserved) {
        this.isReserved = reserved;
    }

    public LocalDateTime getReservedUntil() {
        return reservedUntil;
    }

    public void setReservedUntil(LocalDateTime reservedUntil) {
        this.reservedUntil = reservedUntil;
    }

    public boolean isMaintenance() {
        return maintenance;
    }

    public void setMaintenance(boolean maintenance) {
        this.maintenance = maintenance;
    }

}
