package com.kss.proj.demomavenjavaapp.model;

import java.util.*;
import java.time.LocalDateTime;

/**
 * User entity representing a system user.
 */
public class User {

    private Long id;
    private String userName;  // CHECKSTYLE: should follow naming convention
    private String email;
    private String password;
    private List<String> roles;
    private LocalDateTime createdAt;
    private boolean active;

    public User() {
    }

    public User(Long id, String userName, String email) {
        this.id = id;
        this.userName = userName;
        this.email = email;
        this.roles = new ArrayList<>();
        this.createdAt = LocalDateTime.now();
        this.active = true;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getUserName() {
        return userName;
    }

    public void setUserName(String userName) {
        this.userName = userName;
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

    // SPOTBUGS: EI_EXPOSE_REP - returning mutable internal state
    public List<String> getRoles() {
        return roles;
    }

    // SPOTBUGS: EI_EXPOSE_REP2 - storing reference to mutable object
    public void setRoles(List<String> roles) {
        this.roles = roles;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(LocalDateTime createdAt) {
        this.createdAt = createdAt;
    }

    public boolean isActive() {
        return active;
    }

    public void setActive(boolean active) {
        this.active = active;
    }

    // SPOTBUGS: Bad equals - doesn't check for null properly, no hashCode override
    @Override
    public boolean equals(Object obj) {
        User other = (User) obj;
        return this.id.equals(other.id);
    }

    @Override
    public String toString() {
        return "User{id=" + id + ", userName='" + userName + "', email='" + email + "'}";
    }
}
