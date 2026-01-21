package com.kss.proj.demomavenjavaapp.repository;

import com.kss.proj.demomavenjavaapp.model.User;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import java.util.List;
import static org.junit.jupiter.api.Assertions.*;

class UserRepositoryTest {

    private UserRepository repository;

    @BeforeEach
    void setUp() {
        repository = new UserRepository();
    }

    @Test
    void testFindAll() {
        List<User> users = repository.findAll();
        // Repository initializes with 2 sample users
        assertEquals(2, users.size());
    }

    @Test
    void testFindById() {
        User user = repository.findById(1L);
        assertNotNull(user);
        assertEquals("admin", user.getUserName());
    }

    @Test
    void testFindByIdNotFound() {
        User user = repository.findById(999L);
        assertNull(user);
    }

    @Test
    void testSaveNewUser() {
        User newUser = new User(null, "newuser", "new@example.com");
        User saved = repository.save(newUser);

        assertNotNull(saved.getId());
        assertEquals("newuser", saved.getUserName());
    }

    @Test
    void testDeleteById() {
        assertTrue(repository.existsById(1L));
        repository.deleteById(1L);
        assertFalse(repository.existsById(1L));
    }

    @Test
    void testCount() {
        long count = repository.count();
        assertEquals(2, count);
    }

    // Note: findByEmail and findByUserName tests intentionally missing
    // to demonstrate incomplete coverage
}
