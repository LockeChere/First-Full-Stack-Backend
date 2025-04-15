package com.celestriastudios.challengeweek.dto;

import com.celestriastudios.challengeweek.models.ship.ShipType;
import com.fasterxml.jackson.annotation.JsonAlias;

public class ShipDTO {

    public String imgUrl;
    public String size;
    public boolean carryingDangerous;
    @JsonAlias("ship_type")
    public ShipType shipType;

    public ShipDTO(String imgUrl, String size, boolean carryingDangerous, ShipType shipType) {

        this.imgUrl = imgUrl;
        this.size = size;
        this.carryingDangerous = carryingDangerous;
        this.shipType = shipType;
    }

    public ShipDTO() {
    }

    public String getImgUrl() {
        return imgUrl;
    }

    public void setImgUrl(String imgUrl) {
        this.imgUrl = imgUrl;
    }

    public String getSize() {
        return size;
    }

    public void setSize(String size) {
        this.size = size;
    }

    public boolean isCarryingDangerous() {
        return carryingDangerous;
    }

    public void setCarryingDangerous(boolean carryingDangerous) {
        this.carryingDangerous = carryingDangerous;
    }

    public ShipType getShipType() {
        return shipType;
    }

    public void setShipType(ShipType shipType) {
        this.shipType = shipType;
    }
}
