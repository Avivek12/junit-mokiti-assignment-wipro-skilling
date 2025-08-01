package com.firstjunit;

public class AuthService {

    public boolean validateLogin(String username, String password) {
        if (username == null || password == null || username.isEmpty() || password.isEmpty()) {
            return false;
        }
        return username.equals("admin") && password.equals("password123");
    }
}

