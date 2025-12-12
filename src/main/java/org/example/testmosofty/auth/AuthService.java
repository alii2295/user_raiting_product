package org.example.testmosofty.auth;


import org.example.testmosofty.model.User;
import org.example.testmosofty.repository.UserRepository;
import org.springframework.stereotype.Service;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;


@Service
public class AuthService {
    @Autowired private UserRepository userRepository;
    @Autowired private PasswordEncoder passwordEncoder;
    @Autowired private JwtUtil jwtUtil;

    public AuthResponse register(RegisterRequest req) {
        if (userRepository.findByEmail(req.email).isPresent()) {
            throw new RuntimeException("Email already used");
        }
        User u = new User();
        u.setUsername(req.username);
        u.setEmail(req.email);
        u.setPassword(passwordEncoder.encode(req.password));
        userRepository.save(u);
        String token = jwtUtil.generateToken(u.getEmail());
        return new AuthResponse(token);
    }

    public AuthResponse login(LoginRequest req) {
        User u = userRepository.findByEmail(req.email).orElseThrow(() -> new RuntimeException("User not found"));
        if (!passwordEncoder.matches(req.password, u.getPassword())) throw new RuntimeException("Bad credentials");
        return new AuthResponse(jwtUtil.generateToken(u.getEmail()));
    }
}

