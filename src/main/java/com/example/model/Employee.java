package com.example.model;

import jakarta.persistence.Entity;

import java.util.Date;

import java.util.Set;

import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;


@Setter
@Getter
@ToString
@Entity
@NoArgsConstructor

public class Employee extends AppUser {

    private String firstname;

    private double salary;

    public Employee(String email, String password, Set<Role> role) {
        super(email, password, role);
    }
    

    public Employee(String email, String password, String name, double salary, Set<Role> role, String firstname) {
        super(email, password, name, role);
        this.firstname = firstname;
        this.salary = salary;
    }

    public Employee(Long id, String email, String password, Date createdIn, String name, Set<Role> role, String firstname, double salary) {
        
        super(id, email, password, createdIn, name, role);
        System.out.println("hi");
        this.firstname = firstname;
        this.salary = salary;
    }

    static public Employee mToEntity(ManegerDto Dto) {
        return new Employee(Dto.getId(), Dto.getFirstname(), Dto.getSalary());

    }

    private Employee(Long id, String name, double salary) {
        super.setId(id);
        this.firstname = name;
        this.salary = salary;
    }

   

    

    

}
