/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.example.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;

import jakarta.persistence.Id;
import jakarta.persistence.Inheritance;
import jakarta.persistence.InheritanceType;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.JoinTable;
import jakarta.persistence.ManyToMany;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotEmpty;
import java.time.LocalDateTime;
import java.time.ZoneId;
import java.util.Collection;

import java.util.Date;

import java.util.Set;

import lombok.Data;

import lombok.NoArgsConstructor;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
//import org.springframework.security.core.GrantedAuthority;
//import org.springframework.security.core.userdetails.UserDetails;
//import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
//import org.springframework.security.crypto.password.PasswordEncoder;

/**
 *
 * @author Mohammad
 */
@Entity

@Inheritance(strategy = InheritanceType.JOINED)
@Data
@NoArgsConstructor
public abstract class AppUser implements UserDetails {

    @Id
    @GeneratedValue
    private Long id;
    ////////////////////////////////
    @NotEmpty
    @Email
    @Column(unique = true)
    private String username;
    ///////////////////////////////
    @NotEmpty
    private String password;
    //////////////////////////////
    private Date createdIn;
    /////////////////////////////
    @Column(nullable = false)
    @ManyToMany(fetch = FetchType.EAGER)
    @JoinTable(
            name = "app_user_role", // اسم الجدول الوسيط

            joinColumns = @JoinColumn(name = "user_id"),
            inverseJoinColumns = @JoinColumn(name = "role_id")
    )
    Set<Role> role;
    ////////////////////////////
    private String name;
    private Date accountExpired;
    private boolean accountLocked;
    private Date credentialsExpired;
    private boolean enabled;

    ////////////////////////////
  
    public void setUsername(String username) {
        this.username = username;
    }

    public void setRole(Set<Role> role) {
        this.role = role;
    }

    @Override
    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Long getId() {
        return id;
    }

    @Override
    public String getUsername() {
        return this.username;
    }

    @Override
    public boolean isAccountNonExpired() {
        return true/*accountExpired.after(new Date())*/; // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/OverriddenMethodBody
    }

    @Override
    public boolean isAccountNonLocked() {
        return true /*!accountLocked*/;
    }

    @Override
    public boolean isCredentialsNonExpired() {
        return true/*credentialsExpired.after(new Date())*/;
    }

    @Override
    public boolean isEnabled() {
        return true/*enabled*/;
    }

    public PasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder();
    }

    public AppUser(Long id, String email, String password, Date createdIn, String name, Set<Role> role) {
        this.id = id;
        this.username = email;
        this.password = password;
        this.createdIn = new Date();
        this.name = name;
        this.role = role;
    }

    public AppUser(String email, String password, String name, Set<Role> role) {
        this.username = email;
        this.password = password;
        this.createdIn = new Date();
        this.name = name;
        this.role = role;
    }

    public String getName() {
        return name;
    }

    @Override
    public Collection<? extends GrantedAuthority> getAuthorities() {
        return role; // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

    public Set<Role> getRole() {

        return role;
    }

    public void setName(String name) {
        this.name = name;
    }

    public AppUser(String email, String password, Set<Role> role) {
        System.out.println("iammmmmm");
        this.username = email;
        this.password = password;
        this.createdIn = new Date();
        this.role = role;
        this.name = "UNKOWN";
        LocalDateTime localDateTime = LocalDateTime.of(2027, 12, 31, 23, 59, 59);
        Date date = Date.from(localDateTime.atZone(ZoneId.systemDefault()).toInstant());
        this.accountExpired = date;
        this.accountLocked = false;
        this.credentialsExpired = date;
        this.enabled = true;
    }

//    public void setRole(Set<Role> role) {
//        Set<AppUser> app = new HashSet();
//        app.add(this);
//        role.forEach(r -> r.setUser(app));
//        this.role = role;
//    }
}
