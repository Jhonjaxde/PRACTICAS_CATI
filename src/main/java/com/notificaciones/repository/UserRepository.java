package com.notificaciones.repository;

import com.notificaciones.model.User;
import io.quarkus.mongodb.panache.PanacheMongoRepository;
import jakarta.enterprise.context.ApplicationScoped;

import java.util.List;
import java.util.Optional;

@ApplicationScoped
public class UserRepository implements PanacheMongoRepository<User> {
    
    public Optional<User> findByUserId(String userId) {
        return find("userId", userId).firstResultOptional();
    }
    
    public Optional<User> findByUsername(String username) {
        return find("username", username).firstResultOptional();
    }
    
    public Optional<User> findByEmail(String email) {
        return find("email", email).firstResultOptional();
    }
    
    public List<User> findActiveUsers() {
        return list("active", true);
    }
    
    public List<User> findByActive(Boolean active) {
        return list("active", active);
    }
}
