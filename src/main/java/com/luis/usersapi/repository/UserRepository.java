package com.luis.usersapi.repository;

import com.luis.usersapi.model.User;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.List;

import java.util.Optional;
import java.util.UUID;

@Repository
public class UserRepository {

    private final List<User> users = new ArrayList<>();

    public List<User> findAll() {
        return users;
    }

    public void save(User user) {
        users.add(user);
    }

    public void deleteById(UUID id) {
        users.removeIf(user -> user.getId().equals(id));
    }

    public Optional<User> findById(UUID id) {
        return users.stream()
                .filter(user -> user.getId().equals(id))
                .findFirst();
    }

    public boolean existsByTaxId(String taxId) {
        return users.stream()
                .anyMatch(user -> user.getTaxId().equals(taxId));
    }

}