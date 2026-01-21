package com.kss.proj.demomavenjavaapp.service;

import com.kss.proj.demomavenjavaapp.dto.CreateUserRequest;
import com.kss.proj.demomavenjavaapp.dto.UserResponse;
import com.kss.proj.demomavenjavaapp.exception.DuplicateEmailException;
import com.kss.proj.demomavenjavaapp.repository.UserRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import java.util.List;
import static org.junit.jupiter.api.Assertions.*;

class UserServiceTest {

    private UserService userService;
    private UserRepository userRepository;

    @BeforeEach
    void setUp() {
        userRepository = new UserRepository();
        userService = new UserService(userRepository);
    }

    @Test
    void testGetAllUsers() {
        List<UserResponse> users = userService.getAllUsers();
        assertEquals(2, users.size());
    }

    @Test
    void testCreateUser() {
        CreateUserRequest request = new CreateUserRequest("newuser", "newuser@test.com", "password123");

        UserResponse response = userService.createUser(request);

        assertNotNull(response.getId());
        assertEquals("newuser", response.getUserName());
        assertEquals("newuser@test.com", response.getEmail());
        assertTrue(response.isActive());
    }

    @Test
    void testCreateUserDuplicateEmail() {
        CreateUserRequest request = new CreateUserRequest("another", "admin@example.com", "password");

        assertThrows(DuplicateEmailException.class, () -> {
            userService.createUser(request);
        });
    }

    @Test
    void testValidateCredentials() {
        // admin user has password "admin123" which gets hashed to "hashed_admin123"
        boolean valid = userService.validateCredentials("admin", "admin123");
        assertTrue(valid);

        boolean invalid = userService.validateCredentials("admin", "wrongpassword");
        assertFalse(invalid);
    }

    // Note: Many methods intentionally not tested:
    // - getUserById
    // - updateUser
    // - deleteUser
    // - deactivateUser
    // - getUserStatistics
    // This demonstrates incomplete coverage for JaCoCo
}
