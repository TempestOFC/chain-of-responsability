package com.example.model;

public class LoginPasswordRequest {
    private final String login;
    private final String password;

    public LoginPasswordRequest(String login, String password) {
        this.login = login;
        this.password = password;
    }

    public String getLogin() {
        return login;
    }

    public String getPassword() {
        return password;
    }
}