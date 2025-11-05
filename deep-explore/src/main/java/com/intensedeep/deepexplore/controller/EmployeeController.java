package com.intensedeep.deepexplore.controller;

import com.intensedeep.deepexplore.dto.EmployeeData;
import com.intensedeep.deepexplore.dto.EmployeeRequest;
import com.intensedeep.deepexplore.model.Employee;
import com.intensedeep.deepexplore.service.EmployeeService;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/employee")
@RequiredArgsConstructor
public class EmployeeController {

    private final EmployeeService employeeService;

    @PostMapping("/addEmployee")
    @ResponseStatus(HttpStatus.CREATED)
    public String addEmployee(@RequestBody EmployeeData employeeData) {
        employeeService.addEmployee(employeeData);
        return "Employee record added successfully";
    }

    @PostMapping("/addEmployees")
    @ResponseStatus(HttpStatus.CREATED)
    public String addEmployee(@RequestBody EmployeeRequest employeeRequest) {
        employeeService.addListOfEmployees(employeeRequest);
        return "All employees record added successfully";
    }

    @GetMapping("/getEmployees")
    @ResponseStatus(HttpStatus.OK)
    public Page<Employee> getEmployees(@RequestParam(defaultValue = "0") int page,
                                       @RequestParam(defaultValue = "5") int pageSize,
                                       @RequestParam(defaultValue = "id") String sortBy,
                                       @RequestParam(defaultValue = "asc") String direction) {
        return employeeService.getAllEmployees(page, pageSize, sortBy, direction);
    }
}
