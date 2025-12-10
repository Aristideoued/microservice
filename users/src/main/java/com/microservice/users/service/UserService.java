package com.microservice.users.service;

import org.springframework.stereotype.Service;

import com.microservice.users.model.User;
import com.microservice.users.repository.UserRepository;

import java.util.List;
import java.util.Optional;

@Service
public class UserService {

    private final UserRepository repo;

    public UserService(UserRepository repo) {
        this.repo = repo;
    }

    public List<User> findAll() {
        return repo.findAll();
    }

    public Optional<User> findById(Long id) {
        return repo.findById(id);
    }

    public Optional<User> findByEmail(String email) {
        return repo.findByEmail(email);
    }

    public User create(User user) {
        return repo.save(user);
    }

    public User update(Long id, User data) {
        return repo.findById(id).map(u -> {
            u.setFirstName(data.getFirstName());
            u.setLastName(data.getLastName());
            u.setEmail(data.getEmail());
            u.setPassword(data.getPassword());
            return repo.save(u);
        }).orElseThrow(() -> new RuntimeException("User not found"));
    }

    public void delete(Long id) {
        repo.deleteById(id);
    }
}
