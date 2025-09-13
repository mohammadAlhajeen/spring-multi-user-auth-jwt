package com.example.model;

import java.util.ArrayList;
import java.util.List;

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
public class SecrterEmployeeDto {

    private Long id;
    private String firstname;

    static public SecrterEmployeeDto SecrterDto(Employee employee) {
        //      return SecrterEmployeeDto.builder()
//                .id(employee.getId())
//                .firstname(employee.getFirstname())
//                .build();
        return new SecrterEmployeeDto(employee.getId(), employee.getFirstname());
    }

    static public List<SecrterEmployeeDto> SecrterDto(List<Employee> employees) {
        List<SecrterEmployeeDto> secrterEmployeeDto=new ArrayList<> ();

        for (Employee employee : employees) {
            secrterEmployeeDto.add( new SecrterEmployeeDto(employee.getId(), employee.getFirstname()));
        }
        return secrterEmployeeDto;
    }
}
