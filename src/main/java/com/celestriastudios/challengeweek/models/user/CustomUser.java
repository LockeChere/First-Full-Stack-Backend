package com.celestriastudios.challengeweek.models.user;

import com.celestriastudios.challengeweek.models.ship.Ship;
import com.fasterxml.jackson.annotation.JsonManagedReference;
import jakarta.persistence.*;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import java.util.Collection;
import java.util.Collections;
import java.util.List;
import java.util.Objects;

@Entity
public class CustomUser {

    @Id
    @GeneratedValue
    private long id;

    @ManyToOne
    @JsonManagedReference
    @JoinColumn(name = "faction_id")
    private Faction faction;

    private String email;
    private String password;
    private boolean isAdmin;
    private String role;

    @OneToMany(cascade = CascadeType.MERGE)
    @JsonManagedReference
    private List<Ship> ships;

    @OneToMany(mappedBy = "customUser", cascade = CascadeType.ALL)
    @JsonManagedReference
    private List<Reservation> reservations;

    @Column()
    private int points = 0;

    public CustomUser(String email, String password, boolean isAdmin, String role, List<Ship> ships, Faction faction) {
        this.email = email;
        this.password = password;
        this.role = isAdmin ? "ROLE_ADMIN" : "ROLE_USER";
        this.ships = ships;
        this.faction = faction;
    }

    public CustomUser(String email, String password, boolean isAdmin) {
        this.email = email;
        this.password = password;
        this.isAdmin = isAdmin;
        this.role = isAdmin ? "ROLE_ADMIN" : "ROLE_USER";
    }

    public CustomUser() {
    }



    public long getId() {
        return id;
    }

    public void setId(long id) {
        this.id = id;
    }

    public Faction getFaction() {
        return Objects.requireNonNullElseGet(faction, Faction::new);
    }

    public void setFaction(Faction faction) {
        this.faction = faction;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public boolean isAdmin() {
        return isAdmin;
    }

    public void setAdmin(boolean admin) {
        isAdmin = admin;
    }

    public String getRole() {
        return role;
    }

    public void setRole(String role) {
        this.role = role;
    }

    public List<Reservation> getReservations() {
        return reservations;
    }

    public void setReservations(List<Reservation> reservations) {
        this.reservations = reservations;
    }

    public Collection<GrantedAuthority> getAuthorities() {
        return Collections.singletonList(new SimpleGrantedAuthority(role));
    }

    public List<Ship> getShips() {
        return ships;
    }

    public void setShips(List<Ship> ships) {
        this.ships = ships;
    }

    public int getPoints() {
        return points;
    }

    public void setPoints(int points) {
        this.points = points;
    }
}
