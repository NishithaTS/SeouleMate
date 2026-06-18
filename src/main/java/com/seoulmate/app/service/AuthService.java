package com.seoulmate.app.service;

import com.seoulmate.app.model.AppUser;
import com.seoulmate.app.repository.UserRepository;
import org.springframework.stereotype.Service;

import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.util.HexFormat;
import java.util.Optional;

@Service
public class AuthService {
    private final UserRepository userRepository;
    public AuthService(UserRepository userRepository) { this.userRepository = userRepository; }

    public String hash(String password) {
        try {
            MessageDigest md = MessageDigest.getInstance("SHA-256");
            return HexFormat.of().formatHex(md.digest(password.getBytes(StandardCharsets.UTF_8)));
        } catch (Exception e) { throw new RuntimeException(e); }
    }

    public AppUser register(AppUser user) {
        user.setPassword(hash(user.getPassword()));
        return userRepository.save(user);
    }

    public Optional<AppUser> login(String email, String password) {
        return userRepository.findByEmail(email)
                .filter(user -> user.getPassword().equals(hash(password)));
    }
}
