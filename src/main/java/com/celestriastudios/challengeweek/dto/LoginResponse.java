package com.celestriastudios.challengeweek.dto;

import com.fasterxml.jackson.annotation.JsonAlias;

public class LoginResponse {
    public String email;
    public String token;
    public String role;

    @JsonAlias("faction")
    public UserFaction userFaction;

    public LoginResponse(String email, String token, String role, UserFaction userFaction) {
        this.email = email;
        this.token = token;
        this.role = role;
        this.userFaction = userFaction;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getToken() {
        return token;
    }

    public void setToken(String token) {
        this.token = token;
    }

    public String getRole() {
        return role;
    }

    public void setRole(String role) {
        this.role = role;
    }

    public UserFaction getUserFaction() {
        return userFaction;
    }

    public void setUserFaction(UserFaction userFaction) {
        this.userFaction = userFaction;
    }
}
