package com.celestriastudios.challengeweek.models.user;

import com.celestriastudios.challengeweek.models.Dock;
import com.celestriastudios.challengeweek.models.ship.Ship;
import com.fasterxml.jackson.annotation.JsonBackReference;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToOne;

import java.time.LocalDateTime;

@Entity
public class Reservation {
    @Id
    @GeneratedValue
    private long id;

    @ManyToOne
    @JsonBackReference
    private Ship ship;

    @ManyToOne
    @JsonBackReference
    private Dock dock;

    @ManyToOne
    @JsonBackReference
    private CustomUser customUser;

    private LocalDateTime startTime;
    private LocalDateTime endTime;

    private LocalDateTime createdAt = LocalDateTime.now();

    public Reservation(Ship ship, Dock dock, LocalDateTime startTime, LocalDateTime endTime, LocalDateTime createdAt) {
        this.ship = ship;
        this.dock = dock;
        this.startTime = startTime;
        this.endTime = endTime;
        this.createdAt = createdAt;
    }

    public Reservation(Ship ship, Dock dock, CustomUser customUser, LocalDateTime startTime, LocalDateTime endTime, LocalDateTime createdAt) {
        this.ship = ship;
        this.dock = dock;
        this.customUser = customUser;
        this.startTime = startTime;
        this.endTime = endTime;
        this.createdAt = createdAt;
    }

    public Reservation() {
    }

    public long getId() {
        return id;
    }

    public void setId(long id) {
        this.id = id;
    }


    public Ship getShip() {
        return ship;
    }

    public void setShip(Ship ship) {
        this.ship = ship;
    }

    public Dock getDock() {
        return dock;
    }

    public void setDock(Dock dock) {
        this.dock = dock;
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

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(LocalDateTime createdAt) {
        this.createdAt = createdAt;
    }

    public CustomUser getCustomUser() {
        return customUser;
    }

    public void setCustomUser(CustomUser customUser) {
        this.customUser = customUser;
    }
}
