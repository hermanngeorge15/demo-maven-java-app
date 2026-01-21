package com.kss.proj.demomavenjavaapp.service;

import com.kss.proj.demomavenjavaapp.dto.CreateUserRequest;
import com.kss.proj.demomavenjavaapp.dto.UpdateUserRequest;
import com.kss.proj.demomavenjavaapp.dto.UserResponse;
import com.kss.proj.demomavenjavaapp.exception.DuplicateEmailException;
import com.kss.proj.demomavenjavaapp.exception.UserNotFoundException;
import com.kss.proj.demomavenjavaapp.model.User;
import com.kss.proj.demomavenjavaapp.repository.UserRepository;
import java.util.*;
import java.util.stream.Collectors;
import java.time.LocalDateTime;
import org.springframework.stereotype.Service;

@Service
public class UserService {

    private UserRepository userRepository;
    private static int userCreationCount = 0;  // SPOTBUGS: static mutable field

    public UserService(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    public List<UserResponse> getAllUsers() {
        return userRepository.findAll()
                .stream()
                .map(this::toUserResponse)
                .collect(Collectors.toList());
    }

    public UserResponse getUserById(Long id) {
        User user = userRepository.findById(id);
        // SPOTBUGS: potential NPE - user can be null
        return toUserResponse(user);
    }

    public UserResponse createUser(CreateUserRequest request) {
        // Check for duplicate email
        if (userRepository.existsByEmail(request.getEmail())) {
            throw new DuplicateEmailException(request.getEmail());
        }

        User user = new User();
        user.setUserName(request.getUserName());
        user.setEmail(request.getEmail());
        user.setPassword(hashPassword(request.getPassword()));
        user.setRoles(request.getRoles() != null ? request.getRoles() : new ArrayList<>());
        user.setCreatedAt(LocalDateTime.now());
        user.setActive(true);

        User savedUser = userRepository.save(user);
        userCreationCount++;  // SPOTBUGS: non-thread-safe increment of static field

        return toUserResponse(savedUser);
    }

    public UserResponse updateUser(Long id, UpdateUserRequest request) {
        User user = userRepository.findById(id);
        if (user == null)
            throw new UserNotFoundException(id);  // CHECKSTYLE: missing braces

        if (request.getUserName() != null) {
            user.setUserName(request.getUserName());
        }
        if (request.getEmail() != null) {
            // Check if new email is already taken by another user
            User existingUser = userRepository.findByEmail(request.getEmail());
            if (existingUser != null && !existingUser.getId().equals(id)) {
                throw new DuplicateEmailException(request.getEmail());
            }
            user.setEmail(request.getEmail());
        }
        if (request.getActive() != null) {
            user.setActive(request.getActive());
        }

        return toUserResponse(userRepository.save(user));
    }

    public void deleteUser(Long id) {
        if (!userRepository.existsById(id)) {
            throw new UserNotFoundException(id);
        }
        userRepository.deleteById(id);
    }

    public UserResponse deactivateUser(Long id) {
        User user = userRepository.findById(id);
        if (user == null) {
            throw new UserNotFoundException(id);
        }
        user.setActive(false);
        return toUserResponse(userRepository.save(user));
    }

    // CHECKSTYLE: method too long, could be refactored
    public Map<String, Object> getUserStatistics() {
        Map<String, Object> stats = new HashMap<>();
        List<User> allUsers = userRepository.findAll();

        long totalUsers = allUsers.size();
        long activeUsers = allUsers.stream().filter(User::isActive).count();
        long inactiveUsers = totalUsers - activeUsers;

        Map<String, Long> roleDistribution = new HashMap<>();
        for (User user : allUsers) {
            for (String role : user.getRoles()) {
                roleDistribution.merge(role, 1L, Long::sum);
            }
        }

        stats.put("totalUsers", totalUsers);
        stats.put("activeUsers", activeUsers);
        stats.put("inactiveUsers", inactiveUsers);
        stats.put("roleDistribution", roleDistribution);
        stats.put("totalCreatedThisSession", userCreationCount);

        return stats;
    }

    public boolean validateCredentials(String userName, String password) {
        User user = userRepository.findByUserName(userName);
        if (user == null) {
            return false;
        }
        // Simple password check (in real app, use proper hashing comparison)
        return user.getPassword().equals(hashPassword(password));
    }

    private String hashPassword(String password) {
        // SECURITY ISSUE: Very weak "hashing" - for demo only!
        return "hashed_" + password;
    }

    private UserResponse toUserResponse(User user) {
        UserResponse response = new UserResponse();
        response.setId(user.getId());
        response.setUserName(user.getUserName());
        response.setEmail(user.getEmail());
        response.setRoles(user.getRoles());
        response.setCreatedAt(user.getCreatedAt());
        response.setActive(user.isActive());
        return response;
    }

    public int getCreationCount() {
        return userCreationCount;
    }
}
