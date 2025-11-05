package com.intensedeep.deepexplore.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class EmployeeData {
    //private Long id;
    private String name;
    private String department;
    private double salary;
}
