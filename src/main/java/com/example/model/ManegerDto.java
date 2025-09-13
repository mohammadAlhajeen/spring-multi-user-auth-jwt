package com.example.model;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;

@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
@ToString
@Builder
public class ManegerDto {

    private Long id;
    private String firstname;
    private double salary;
    private String username;
    private String password;

  public  static  ManegerDto empManegerToDto(Employee employee) {
        return ManegerDto.builder()
                .id(employee.getId())
                .firstname(employee.getFirstname())
                .username("")
                .password(employee.getPassword())
                .salary(employee.getSalary())
                .build();
    }

}
