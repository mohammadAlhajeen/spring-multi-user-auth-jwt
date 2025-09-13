/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.example.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.stereotype.Service;

import com.example.model.LogDto;
import com.example.security.jwt.JwtResponse;
import com.example.security.jwt.JwtUtil;

@Service
public class AuthService {
    @Autowired
    private AuthenticationManager authenticationManager;
    @Autowired
    private JwtUtil jwtUtils;

    public JwtResponse loginUser(LogDto logDTO) {
        authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(logDTO.getUsername(), logDTO.getPassword()));
        var jwt = jwtUtils.JwtGenerator(logDTO.getUsername());
        return JwtResponse
                .builder()
                .token(jwt)
                .build();
    }

}
