package com.celestriastudios.challengeweek.dto;

import java.time.LocalDateTime;

public class ReservationDTO {
    public long shipId;
    public long dockId;
    public LocalDateTime startTime;
    public LocalDateTime endTime;

    public ReservationDTO(long shipId, long dockId, LocalDateTime startTime, LocalDateTime endTime) {
        this.shipId = shipId;
        this.dockId = dockId;
        this.startTime = startTime;
        this.endTime = endTime;
    }

    public LocalDateTime getStartTime() {
        return startTime;
    }

    public void setStartTime(LocalDateTime startTime) {
        this.startTime = startTime;
    }

    public LocalDateTime getEndTime() {
        return endTime;
    }

    public void setEndTime(LocalDateTime endTime) {
        this.endTime = endTime;
    }

    public long getShipId() {
        return shipId;
    }

    public void setShipId(long shipId) {
        this.shipId = shipId;
    }

    public long getDockId() {
        return dockId;
    }

    public void setDockId(long dockId) {
        this.dockId = dockId;
    }

}
