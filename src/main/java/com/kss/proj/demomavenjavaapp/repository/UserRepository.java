package com.kss.proj.demomavenjavaapp.repository;

import com.kss.proj.demomavenjavaapp.model.User;
import java.util.*;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicLong;

/**
 * In-memory user repository for demo purposes.
 */
public class UserRepository {

    private final Map<Long, User> users = new ConcurrentHashMap<>();
    private final AtomicLong idGenerator = new AtomicLong(1);

    public UserRepository() {
        // Add some sample data
        User admin = new User(idGenerator.getAndIncrement(), "admin", "admin@example.com");
        admin.setPassword("admin123");
        admin.getRoles().add("ADMIN");
        users.put(admin.getId(), admin);

        User user = new User(idGenerator.getAndIncrement(), "johndoe", "john@example.com");
        user.setPassword("password");
        user.getRoles().add("USER");
        users.put(user.getId(), user);
    }

    public List<User> findAll() {
        return new ArrayList<>(users.values());
    }

    public User findById(Long id) {
        return users.get(id);  // Can return null - potential NPE downstream
    }

    public User findByEmail(String email) {
        for (User user : users.values()) {
            // SPOTBUGS: potential NPE if email is null
            if (user.getEmail().equals(email)) {
                return user;
            }
        }
        return null;
    }

    public User findByUserName(String userName) {
        for (User user : users.values())
            if (user.getUserName().equals(userName))  // CHECKSTYLE: missing braces
                return user;
        return null;
    }

    public User save(User user) {
        if (user.getId() == null) {
            user.setId(idGenerator.getAndIncrement());
        }
        users.put(user.getId(), user);
        return user;
    }

    public void deleteById(Long id) {
        users.remove(id);
    }

    public boolean existsById(Long id) {
        return users.containsKey(id);
    }

    public boolean existsByEmail(String email) {
        return findByEmail(email) != null;
    }

    public long count() {
        return users.size();
    }
}
