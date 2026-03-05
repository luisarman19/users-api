package com.luis.usersapi.service;

import com.luis.usersapi.model.User;
import com.luis.usersapi.repository.UserRepository;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.time.ZoneId;
import java.util.List;
import java.util.UUID;
import com.luis.usersapi.util.AESUtil;
import com.luis.usersapi.dto.LoginRequest;

@Service
public class UserService {

    private final UserRepository userRepository;

    public UserService(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    @SuppressWarnings("unchecked")
    public List<User> getAllUsers(String sortedBy) {

        List<User> users = userRepository.findAll();

        if (sortedBy == null || sortedBy.isEmpty()) {
            return users;
        }

        return users.stream()
                .sorted((u1, u2) -> {
                    try {

                        var field = User.class.getDeclaredField(sortedBy);
                        field.setAccessible(true);

                        Comparable<Object> value1 = (Comparable<Object>) field.get(u1);
                        Comparable<Object> value2 = (Comparable<Object>) field.get(u2);

                        return value1.compareTo(value2);

                    } catch (Exception e) {
                        return 0;
                    }
                })
                .toList();
    }

    public List<User> filterUsers(String filter) {

        List<User> users = userRepository.findAll();

        if (filter == null || filter.isEmpty()) {
            return users;
        }

        String[] parts = filter.split("\\+");

        if (parts.length != 3) {
            return users;
        }

        String fieldName = parts[0];
        String operator = parts[1];
        String value = parts[2];

        return users.stream().filter(user -> {
            try {

                var field = User.class.getDeclaredField(fieldName);
                field.setAccessible(true);

                Object fieldValue = field.get(user);

                if (fieldValue == null) {
                    return false;
                }

                String fieldStr = fieldValue.toString();

                return switch (operator) {
                    case "co" -> fieldStr.contains(value);
                    case "eq" -> fieldStr.equals(value);
                    case "sw" -> fieldStr.startsWith(value);
                    case "ew" -> fieldStr.endsWith(value);
                    default -> false;
                };

            } catch (Exception e) {
                return false;
            }

        }).toList();
    }

    public void deleteUser(UUID id) {
        userRepository.deleteById(id);
    }

    public User createUser(User user) {

        if (userRepository.existsByTaxId(user.getTaxId())) {
            throw new RuntimeException("tax_id already exists");
        }

        user.setId(UUID.randomUUID());

        user.setCreatedAt(
                LocalDateTime.now(
                        ZoneId.of("Indian/Antananarivo")));

        // encrypt password
        user.setPassword(
                AESUtil.encrypt(user.getPassword()));

        userRepository.save(user);

        return user;
    }

    public User updateUser(UUID id, User updatedUser) {

        var userOptional = userRepository.findById(id);

        if (userOptional.isEmpty()) {
            return null;
        }

        User user = userOptional.get();

        if (updatedUser.getEmail() != null)
            user.setEmail(updatedUser.getEmail());

        if (updatedUser.getName() != null)
            user.setName(updatedUser.getName());

        if (updatedUser.getPhone() != null)
            user.setPhone(updatedUser.getPhone());

        if (updatedUser.getTaxId() != null)
            user.setTaxId(updatedUser.getTaxId());

        if (updatedUser.getAddresses() != null)
            user.setAddresses(updatedUser.getAddresses());

        return user;
    }

    public boolean login(LoginRequest request) {

        List<User> users = userRepository.findAll();

        String encryptedPassword = AESUtil.encrypt(request.getPassword());

        return users.stream()
                .anyMatch(user -> user.getTaxId().equals(request.getTaxId()) &&
                        user.getPassword().equals(encryptedPassword));
    }

}