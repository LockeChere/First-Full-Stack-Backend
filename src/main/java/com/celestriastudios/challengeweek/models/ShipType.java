package com.celestriastudios.challengeweek.models;

import com.fasterxml.jackson.annotation.JsonBackReference;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;

import java.util.List;

@Entity
public class ShipType {
    @Id
    @GeneratedValue
    private int id;

    private String type;

    @OneToMany
    @JsonBackReference
    private List<Ship> ships;

    public ShipType() {
    }

    public ShipType(String type, List<Ship> ships) {
        this.type = type;
        this.ships = ships;
    }

    public String getType() {
        return type;
    }

    public void setType(String type) {
        this.type = type;
    }

    public List<Ship> getShips() {
        return ships;
    }

    public void setShips(List<Ship> ships) {
        this.ships = ships;
    }
}
