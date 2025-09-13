/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.example.service;

import java.util.Set;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import com.example.model.AppUser;
import com.example.model.LogDto;
import com.example.model.Role;
import com.example.model.UserRepository;
import com.example.security.jwt.JwtResponse;
import com.example.security.jwt.JwtUtil;

/**
 *
 * @author Mohammad
 */
@Service
public class UserService implements UserDetailsService {

    @Autowired
    UserRepository userRepository;
    @Autowired
    JwtUtil jwtUtils;
   

    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
        System.out.println("i am user LOAD");
        long startTime = System.currentTimeMillis();

        AppUser user = userRepository.findByUsernameWithRoles(username)
                .orElseThrow(() -> new UsernameNotFoundException(""));

        long endTime = System.currentTimeMillis();
        System.out.println("Time for loadUserByUsername= " + (endTime - startTime));
   
        return user;
    }

    public PasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder();
    }

    public boolean isEmpty() {
        return userRepository.findAll().isEmpty();
    }

    public boolean existsByUsername(String username) {
        return userRepository.existsByUsername(username);
    }

    public JwtResponse registerUser(String username, String password, Set<Role> role) {
        AppUser user = null;
        System.out.println("i am user register");
        user.setUsername(username);
        user.setRole(role);
        user.setPassword(passwordEncoder().encode(user.getPassword()));
        this.userRepository.save(user);
        var jwt = jwtUtils.JwtGenerator(username);
        return JwtResponse
                .builder()
                .token(jwt)
                .build();
    }

}