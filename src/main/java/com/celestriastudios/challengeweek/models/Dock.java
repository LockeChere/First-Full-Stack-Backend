package com.celestriastudios.challengeweek.models;

import com.celestriastudios.challengeweek.models.ship.Ship;
import com.fasterxml.jackson.annotation.JsonBackReference;
import com.fasterxml.jackson.annotation.JsonManagedReference;
import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
public class Dock {
    @Id
    @GeneratedValue
    private long id;

    private String size; //SMALL MEDIUM LARGE

    private boolean reserved;

    private LocalDateTime reservedUntil;

    private boolean maintenance;

    @OneToOne
    @JoinColumn(name = "ship_id", referencedColumnName = "id", nullable = true)
    @JsonManagedReference
    private Ship ship;

    public Dock(String size, boolean reserved, LocalDateTime reservedUntil, boolean maintenance, Ship ship) {
        this.size = size;
        this.reserved = reserved;
        this.reservedUntil = reservedUntil;
        this.maintenance = maintenance;
        this.ship = ship;
    }

    public Dock(String size, boolean reserved, LocalDateTime reservedUntil, boolean maintenance) {
        this.size = size;
        this.reserved = reserved;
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

    public boolean isReserved() {
        return reserved;
    }

    public void setReserved(boolean reserved) {
        this.reserved = reserved;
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
