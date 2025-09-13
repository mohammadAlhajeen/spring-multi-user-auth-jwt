package com.example.service;

import com.example.model.AppUser;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
//import org.springframework.security.core.userdetails.User;
//import org.springframework.security.core.userdetails.UserDetails;
//import org.springframework.security.core.userdetails.UserDetailsService;
//import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import com.example.model.Employee;
import com.example.model.EmployeeRepository;
import com.example.model.ManegerDto;
import com.example.model.Role;
import com.example.model.SecrterEmployeeDto;
import com.example.model.UserRepository;

import jakarta.transaction.Transactional;
import java.util.Arrays;
import java.util.Collection;
import java.util.HashSet;
import java.util.Set;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UsernameNotFoundException;

@Service
@Transactional

public class EmployeeService extends UserService {

    @Autowired
    private EmployeeRepository employeeRepository;
    @Autowired
    private UserRepository userRepository;

    public SecrterEmployeeDto getEmployeeDto(Long Id) {
        Employee emp = employeeRepository.findById(Id).orElse(new Employee());
        return SecrterEmployeeDto.SecrterDto(emp);
    }

    public ManegerDto createEmployee(ManegerDto mEmployee) {
        Employee emp = Employee.mToEntity(mEmployee);
        return ManegerDto.empManegerToDto(employeeRepository.save(emp));
    }

    public Employee createEmployeeTest(Employee employee) {
        Long str = System.currentTimeMillis();
        if (employee.getUsername() == null || employee.getPassword() == null) {
            throw new NullPointerException("email should not be Null");

        }
        if (userRepository.findByUsername1(employee.getUsername()) == 1) {
            Long end = System.currentTimeMillis();
            System.out.println("time for add emp= " + (end - str));
            throw new IllegalArgumentException("user is exist");
        }
        employee.setPassword(passwordEncoder().encode(employee.getPassword()));

        Set<Role> r = new HashSet<>(Arrays.asList(new Role(2L)));
        employee.setRole(r);
        employeeRepository.save(employee);
        Long end = System.currentTimeMillis();
        System.out.println("time for add emp= " + (end - str));
        return employee;

    }

    public List<Employee> findByFirstNameEmployee(String firstName) {

        List<Employee> emp = employeeRepository.findByFirstname(firstName);

        return emp;
    }

    public ManegerDto updateEmployee(ManegerDto mEmployee) {
        Employee emp = Employee.mToEntity(mEmployee);
        return ManegerDto.empManegerToDto(employeeRepository.save(emp));
    }

    public void deleteEmployee(Long Id) {
        employeeRepository.deleteById(Id);
    }

    public List<SecrterEmployeeDto> getAllEmployees() {
        List<Employee> emp = employeeRepository.findAll();
        return SecrterEmployeeDto.SecrterDto(emp);

    }

}
