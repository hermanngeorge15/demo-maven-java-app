package com.kss.proj.demomavenjavaapp.exception;

public class UserNotFoundException extends RuntimeException {

    private Long userId;

    public UserNotFoundException(Long userId) {
        super("User not found with id: " + userId);
        this.userId = userId;
    }

    public UserNotFoundException(String message) {
        super(message);
    }

    public Long getUserId() {
        return userId;
    }
}
