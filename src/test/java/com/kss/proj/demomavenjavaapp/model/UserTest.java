package com.kss.proj.demomavenjavaapp.model;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class UserTest {

    @Test
    void testUserCreation() {
        User user = new User(1L, "testuser", "test@example.com");

        assertEquals(1L, user.getId());
        assertEquals("testuser", user.getUserName());
        assertEquals("test@example.com", user.getEmail());
        assertTrue(user.isActive());
        assertNotNull(user.getRoles());
        assertNotNull(user.getCreatedAt());
    }

    @Test
    void testSettersAndGetters() {
        User user = new User();
        user.setId(2L);
        user.setUserName("john");
        user.setEmail("john@test.com");
        user.setPassword("secret");
        user.setActive(false);

        assertEquals(2L, user.getId());
        assertEquals("john", user.getUserName());
        assertEquals("john@test.com", user.getEmail());
        assertEquals("secret", user.getPassword());
        assertFalse(user.isActive());
    }

    @Test
    void testToString() {
        User user = new User(1L, "admin", "admin@example.com");
        String str = user.toString();

        assertTrue(str.contains("admin"));
        assertTrue(str.contains("admin@example.com"));
    }

    // Note: equals() test intentionally missing to demonstrate incomplete coverage
    // and the SpotBugs issue with missing hashCode
}
