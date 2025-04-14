package com.celestriastudios.challengeweek.models;

import com.celestriastudios.challengeweek.models.Ship;
import com.fasterxml.jackson.annotation.JsonBackReference;
import jakarta.persistence.*;

@Entity
public class Dock {
    @Id
    @GeneratedValue
    private long id;

    @OneToOne
    @PrimaryKeyJoinColumn
    @JsonBackReference
    private Ship shipId;

    private String size;

    private boolean reserved;

    private double reservedTime;

    private boolean maintenance;

    public Dock(String size, boolean reserved, double reservedTime, boolean maintenance) {
        this.size = size;
        this.reserved = reserved;
        this.reservedTime = reservedTime;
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

    public Ship getShipId() {
        return shipId;
    }

    public void setShipId(Ship shipId) {
        this.shipId = shipId;
    }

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

    public double getReservedTime() {
        return reservedTime;
    }

    public void setReservedTime(double reservedTime) {
        this.reservedTime = reservedTime;
    }

    public boolean isMaintenance() {
        return maintenance;
    }

    public void setMaintenance(boolean maintenance) {
        this.maintenance = maintenance;
    }
}
