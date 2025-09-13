package com.example.service;

import org.springframework.stereotype.Service;

import com.example.model.Maneger;
import com.example.model.Role;
import com.example.security.jwt.JwtResponse;
import java.util.Set;

@Service
public class ManagerService extends UserService {
    @Override
    public JwtResponse registerUser(String username, String password ,Set <Role> roles) {
        Maneger user = new Maneger();
        System.out.println("i am user register");
        user.setUsername(username);
        user.setRole(roles);
        user.setPassword(passwordEncoder().encode(user.getPassword()));
        this.userRepository.save(user);
        var jwt = jwtUtils.JwtGenerator(username);
        return JwtResponse
                .builder()
                .token(jwt)
                .build();
    }

    
}
