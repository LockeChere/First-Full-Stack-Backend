package com.celestriastudios.challengeweek.models.ship;

import com.celestriastudios.challengeweek.models.user.CustomUser;
import com.celestriastudios.challengeweek.models.Dock;
import com.fasterxml.jackson.annotation.JsonBackReference;
import com.fasterxml.jackson.annotation.JsonManagedReference;
import jakarta.persistence.*;

@Entity
public class Ship {

    @Id
    @GeneratedValue
    private long id;

    @ManyToOne(cascade = CascadeType.MERGE)
    @JsonBackReference
    private CustomUser customUser;

    private String size;

    @ManyToOne(cascade = CascadeType.MERGE)
    @JsonManagedReference
    private ShipType shipType;

    private String imageUrl;
    private boolean carryingDangerous = false;

    private boolean isMilitary = false;

    @OneToOne(mappedBy = "ship", fetch = FetchType.LAZY,cascade = CascadeType.ALL)
    @JsonBackReference
    private Dock dock;

    public Ship() {
    }

    public Ship(CustomUser customUser, String size, ShipType shipType, String imageUrl, boolean carryingDangerous) {
        this.customUser = customUser;
        this.size = size;
        this.shipType = shipType;
        this.imageUrl = imageUrl;
        this.carryingDangerous = carryingDangerous;
    }

    public Ship(CustomUser customUser, String size, ShipType shipType, String imageUrl, boolean carryingDangerous, Dock dock) {
        this.customUser = customUser;
        this.size = size;
        this.shipType = shipType;
        this.imageUrl = imageUrl;
        this.carryingDangerous = carryingDangerous;
        this.dock = dock;
    }

    public Ship(String size, ShipType shipType, String imageUrl, boolean carryingDangerous) {
        this.size = size;
        this.shipType = shipType;
        this.imageUrl = imageUrl;
        this.carryingDangerous = carryingDangerous;
    }

    public long getId() {
        return id;
    }

    public void setId(long id) {
        this.id = id;
    }

    public CustomUser getCustomUser() {
        return customUser;
    }

    public void setCustomUser(CustomUser owner) {
        this.customUser = owner;
    }

    public String getSize() {
        return size;
    }

    public void setSize(String size) {
        this.size = size;
    }

    public ShipType getShipType() {
        return shipType;
    }

    public void setShipType(ShipType shipType) {
        this.shipType = shipType;
    }

    public String getImageUrl() {
        return imageUrl;
    }

    public void setImageUrl(String imageUrl) {
        this.imageUrl = imageUrl;
    }

    public boolean isCarryingDangerous() {
        return carryingDangerous;
    }

    public void setCarryingDangerous(boolean carryingDangerous) {
        this.carryingDangerous = carryingDangerous;
    }

    public boolean isMilitary() {
        return isMilitary;
    }

    public void setMilitary(boolean military) {
        isMilitary = military;
    }
}
