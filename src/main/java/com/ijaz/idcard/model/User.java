package com.ijaz.idcard.model;

import java.time.LocalDateTime;

public class User {
    private String id;
    private String username;
    private String password;
    private LocalDateTime createdAt;
    private boolean skipMode;

    public User() {}

    public User(String id, String username, String password, LocalDateTime createdAt) {
        this.id = id;
        this.username = username;
        this.password = password;
        this.createdAt = createdAt;
        this.skipMode = false;
    }

    public User(String username, boolean skipMode) {
        this.username = username;
        this.skipMode = skipMode;
    }

    // Getters and setters
    public String getId() { return id; }
    public void setId(String id) { this.id = id; }

    public String getUsername() { return username; }
    public void setUsername(String username) { this.username = username; }

    public String getPassword() { return password; }
    public void setPassword(String password) { this.password = password; }

    public LocalDateTime getCreatedAt() { return createdAt; }
    public void setCreatedAt(LocalDateTime createdAt) { this.createdAt = createdAt; }

    public boolean isSkipMode() { return skipMode; }
    public void setSkipMode(boolean skipMode) { this.skipMode = skipMode; }
}
