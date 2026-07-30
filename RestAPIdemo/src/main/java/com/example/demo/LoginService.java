package com.example.demo;

import java.util.Optional;
import org.springframework.stereotype.Service;
import jakarta.annotation.PostConstruct;

@Service
public class LoginService {

    private final UserRepository userRepository;

    public LoginService(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    @PostConstruct
    public void seedUsers() {
        if (userRepository.count() == 0) {
            userRepository.save(new User("admin", "admin123"));
            userRepository.save(new User("user1", "pass1"));
            userRepository.save(new User("user2", "pass2"));
        }
    }

    public boolean login(String username, String password) {
        Optional<User> user = userRepository.findByUsername(username);
        return user.isPresent() && user.get().getPassword().equals(password);
    }
}
