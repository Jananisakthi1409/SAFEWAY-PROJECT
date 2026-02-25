package com.safeway.service;

import com.safeway.entity.User;
import com.safeway.repository.UserRepository;
import com.safeway.security.JwtUtil;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

@Service
public class AuthService {

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private JwtUtil jwtUtil;

    private BCryptPasswordEncoder encoder = new BCryptPasswordEncoder();

    public User register(User user) {
        user.setPassword(encoder.encode(user.getPassword()));
        return userRepository.save(user);
    }

    public String login(String phone, String password) {
        User user = userRepository.findByPhone(phone);
        if (user != null && encoder.matches(password, user.getPassword())) {
            return jwtUtil.generateToken(user.getPhone(), user.getRole());
        }
        return "INVALID_CREDENTIALS";
    }
}
