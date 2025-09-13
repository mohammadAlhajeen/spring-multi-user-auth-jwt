/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package com.example.model;

import java.util.Optional;
import java.util.Set;
import org.springframework.data.jpa.repository.EntityGraph;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.security.core.userdetails.User;
import org.springframework.stereotype.Repository;

/**
 *
 * @author Mohammad
 */
@Repository
public interface UserRepository extends JpaRepository<AppUser, Long> {

    @Query(value = "SELECT CASE WHEN (EXISTS (select u.username from  app_user u where u.username = :username)) THEN 1 ELSE 0 END", nativeQuery = true)
    Integer findByUsername1(@Param("username") String username);

    @Query("SELECT u FROM AppUser u LEFT JOIN FETCH u.role WHERE u.username = :username")
    public Optional<AppUser> findByUsernameWithRoles(@Param("username") String username);

    public Optional<AppUser> findByUsername(String username);
    public boolean existsByUsername(String username);
    // @Query("SELECT new com.example.model.LogDto(a.id,a.username,a.password) FROM
    // AppUser a WHERE a.username = :username")
    // public Optional<LogDto> findByUsername(@Param("username") String username);
    //
    //
    // @Query("SELECT new com.example.model.RoleDto(r.id,r.name) from Role r JOIN
    // r.user u WHERE u.id = :id")
    // public Optional<Set<RoleDto>> findRoles(@Param("id") Long id);
}
