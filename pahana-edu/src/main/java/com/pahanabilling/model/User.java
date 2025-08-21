package com.pahanabilling.model;

import java.util.Objects;


public class User {
    private String username;
    private String password;
    private String role; // "admin" or "staff"

    public User() {}

    public User(String username, String password, String role) {
        setUsername(username);
        setPassword(password);
        setRole(role);
    }

    public String getUsername() { return username; }
    public void setUsername(String username) {
        this.username = username == null ? null : username.trim();
    }

    public String getPassword() { return password; }
    public void setPassword(String password) {
        this.password = password == null ? null : password.trim();
    }

    public String getRole() { return role; }
    public void setRole(String role) {
        this.role = role == null ? null : role.trim().toLowerCase();
    }

    public boolean isAdmin() {
        return "admin".equalsIgnoreCase(role);
    }

    @Override public String toString() {
        return "User{username='" + username + "', role='" + role + "'}";
    }
    @Override public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof User)) return false;
        User user = (User) o;
        return Objects.equals(username, user.username);
    }
    @Override public int hashCode() { return Objects.hash(username); }
}
