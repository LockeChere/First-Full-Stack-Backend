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

    private boolean isOccupied;

    private double occupiedTill;

    private boolean maintenance;

    public Dock(String size, boolean reserved, double reservedTime, boolean maintenance) {
        this.size = size;
        this.isOccupied = reserved;
        this.occupiedTill = reservedTime;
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
        return isOccupied;
    }

    public void setReserved(boolean reserved) {
        this.isOccupied = reserved;
    }

    public double getReservedTime() {
        return occupiedTill;
    }

    public void setReservedTime(double reservedTime) {
        this.occupiedTill = reservedTime;
    }

    public boolean isMaintenance() {
        return maintenance;
    }

    public void setMaintenance(boolean maintenance) {
        this.maintenance = maintenance;
    }
}
