/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/springframework/Repository.java to edit this template
 */
package com.example.model;

import org.springframework.data.repository.CrudRepository;

/**
 *
 * @author Mohammad
 */
public interface RoleRepo extends CrudRepository<Role,Long> {
    
}
