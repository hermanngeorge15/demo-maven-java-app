package com.kss.proj.demomavenjavaapp.dto;

import java.util.List;

public class CreateUserRequest {

    private String userName;
    private String email;
    private String password;
    private List<String> roles;

    public CreateUserRequest() {}

    public CreateUserRequest(String userName, String email, String password) {
        this.userName = userName;
        this.email = email;
        this.password = password;
    }

    public String getUserName() { return userName; }
    public void setUserName(String userName) { this.userName = userName; }

    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }

    public String getPassword() { return password; }
    public void setPassword(String password) { this.password = password; }

    public List<String> getRoles() { return roles; }
    public void setRoles(List<String> roles) { this.roles = roles; }
}
