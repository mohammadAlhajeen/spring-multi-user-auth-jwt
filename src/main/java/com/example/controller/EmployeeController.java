package com.example.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.example.model.Employee;
import com.example.model.ManegerDto;
import com.example.model.SecrterEmployeeDto;
import com.example.service.EmployeeService;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.context.request.WebRequest;

@RestController
@RequestMapping("/employees")
public class EmployeeController {

    @Autowired
    EmployeeService employeeServices;

    /**
     *
     * @return
     */
    @GetMapping("/AllEmployees")
    public ResponseEntity<List<SecrterEmployeeDto>> findAll( WebRequest r) {
        try {
           
            System.out.println(r.getRemoteUser()+" "+r.getDescription(false)+" "+r.getLocale()+" "+r.getSessionId());
            return new ResponseEntity<>(employeeServices.getAllEmployees(), HttpStatus.OK);
        } catch (Exception e) {
            System.out.println(e);
            return new ResponseEntity<>(HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }

    @GetMapping("/get-emp")
    public ResponseEntity<SecrterEmployeeDto> find(@RequestParam Long Id) {

        SecrterEmployeeDto employee = employeeServices.getEmployeeDto(Id);
        return new ResponseEntity<>(employee, HttpStatus.OK);
    }

    @GetMapping("/firstName={firstName}")
    public ResponseEntity<List <Employee>> find(@PathVariable String firstName) {

       List <Employee> employee = employeeServices.findByFirstNameEmployee(firstName);
       
        return new ResponseEntity<>(employee, HttpStatus.OK);
    }

    @PostMapping()
    public ResponseEntity<ManegerDto> createEmployee(@RequestBody ManegerDto employee) {
        try {

            return new ResponseEntity<ManegerDto>(employeeServices.createEmployee(employee), HttpStatus.OK);
        } catch (Exception e) {
            return new ResponseEntity<>(HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }
 @PostMapping("/e")
 public ResponseEntity<?> createEmployee(@RequestBody Employee employee) {
     Long str=System.currentTimeMillis();
     
        try {
            Employee emp=employeeServices.createEmployeeTest(employee);
            System.out.println(emp.toString());
            Long end = System.currentTimeMillis();
            System.out.println("time for cotroller= " + (end - str));
            return new ResponseEntity<>(emp, HttpStatus.OK);
            
        } catch (Exception  e) {
            System.out.println(e);
            Long end = System.currentTimeMillis();
            System.out.println("time for cotroller= " + (end - str));
            return new ResponseEntity<>(e.getLocalizedMessage(),HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }
    @PutMapping("/update")
    public ResponseEntity<ManegerDto> update(@RequestBody ManegerDto employee) {
        try {

            return new ResponseEntity<>(employeeServices.updateEmployee(employee), HttpStatus.OK);
        } catch (Exception e) {
            return new ResponseEntity<>(HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<?> delete(@PathVariable Long id) {
        try {
            employeeServices.deleteEmployee(id);
            return new ResponseEntity<>("The employee " + id + " is Deleted", HttpStatus.OK);
        } catch (Exception e) {
            return new ResponseEntity<>(HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }
}
