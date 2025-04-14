package com.celestriastudios.challengeweek.models;

import com.celestriastudios.challengeweek.models.ship.Ship;
import com.fasterxml.jackson.annotation.JsonBackReference;
import jakarta.persistence.*;

import java.time.LocalDateTime;

@Entity
public class Dock {
    @Id
    @GeneratedValue
    private long id;

//    @OneToOne
//    @PrimaryKeyJoinColumn
//    @JsonBackReference
//    private Ship shipId;

    private String size; //SMALL MEDIUM LARGE

    private boolean reserved;

//    private double reservedTime;

    private LocalDateTime reservedUntil;

    private boolean maintenance;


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

//    public Ship getShipId() {
//        return shipId;
//    }
//
//    public void setShipId(Ship shipId) {
//        this.shipId = shipId;
//    }

    public String getSize() {
        return size;
    }

    public void setSize(String size) {
        this.size = size;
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

    //    public double getReservedTime() {
//        return reservedTime;
//    }
//
//    public void setReservedTime(double reservedTime) {
//        this.reservedTime = reservedTime;
//    }

    public boolean isMaintenance() {
        return maintenance;
    }

    public void setMaintenance(boolean maintenance) {
        this.maintenance = maintenance;
    }
}
