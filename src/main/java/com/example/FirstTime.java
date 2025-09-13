/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.example;

import com.example.model.AppUser;
import com.example.model.Employee;
import com.example.model.Maneger;
import com.example.model.Role;
import com.example.model.UserRepository;
import java.util.Arrays;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import org.springframework.beans.factory.annotation.Autowired;

import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;

import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

/**
 *
 * @author Mohammad
 */
@Component
public class FirstTime implements CommandLineRunner {

//    public PasswordEncoder passwordEncoder() {
//        return new BCryptPasswordEncoder();
//    }
//    @Autowired
//    UserRepository userRepository ;
//
// 
    

    @Override
    public void run(String... args) throws Exception {

//              AppUser admin = new Maneger();
//            admin.setUsername("admin2");
//            admin.setPassword(passwordEncoder().encode("admin123"));
//       
//            if(userRepository.findByUsername1(admin.getUsername())==null){
//             userRepository.save(admin);   
//            }
//                    
                    
                    
                    
                    
            
//
//            AppUser user = new Employee();
//            user.setUsername("user2");
//            user.setPassword(passwordEncoder().encode("user123"));
//        
//            if(userRepository.findByUsername1(admin.getUsername())==null){
//             userRepository.save(admin);   
//            }
    }
    
  
}
