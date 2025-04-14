package com.celestriastudios.challengeweek.models;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;

@Entity
public class Dock {
    @Id
    @GeneratedValue
    private Long shipId;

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

    public Long getShipId() {
        return shipId;
    }

    public void setShipId(Long shipId) {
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
