package com.celestriastudios.challengeweek.dto;

import com.celestriastudios.challengeweek.models.ship.ShipType;
import com.fasterxml.jackson.annotation.JsonAlias;

public class ShipDTO {

    public String imgUrl;
    public String size;
    public boolean carryingDangerous;

    @JsonAlias("ship_type_id")
    public Long shipTypeId;

    public ShipDTO(String imgUrl, String size, boolean carryingDangerous, Long shipTypeId) {
        this.imgUrl = imgUrl;
        this.size = size;
        this.carryingDangerous = carryingDangerous;
        this.shipTypeId = shipTypeId;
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

    public Long getShipTypeId() {
        return shipTypeId;
    }

    public void setShipTypeId(Long shipTypeId) {
        this.shipTypeId = shipTypeId;
    }
}
