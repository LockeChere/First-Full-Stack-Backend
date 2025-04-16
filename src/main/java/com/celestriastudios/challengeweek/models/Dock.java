package com.celestriastudios.challengeweek.models;

import com.celestriastudios.challengeweek.models.ship.Ship;
import com.fasterxml.jackson.annotation.JsonManagedReference;
import jakarta.persistence.*;

@Entity
public class Dock {
    @Id
    @GeneratedValue
    private long id;

    private String size;
    private boolean maintenance;
    private long level;

    @OneToOne(cascade = CascadeType.ALL)
    @JoinColumn(name = "ship_id", referencedColumnName = "id", nullable = true)
    @JsonManagedReference
    private Ship currentShip;

    public Dock(String size, boolean maintenance, Ship currentShip) {
        this.size = size;
        this.maintenance = maintenance;
        this.currentShip = currentShip;
    }

    public Dock(String size, boolean maintenance, long level) {
        this.size = size;
        this.maintenance = maintenance;
        this.level = level;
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

    public Ship getCurrentShip() {
        return currentShip;
    }

    public void setCurrentShip(Ship ship) {
        this.currentShip = ship;
    }

    public boolean isMaintenance() {
        return maintenance;
    }

    public void setMaintenance(boolean maintenance) {
        this.maintenance = maintenance;
    }

    public long getLevel() {
        return level;
    }

    public void setLevel(long level) {
        this.level = level;
    }
}
