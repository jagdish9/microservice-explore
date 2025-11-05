package com.intensedeep.deepexplore.service;

import com.intensedeep.deepexplore.dto.EmployeeData;
import com.intensedeep.deepexplore.dto.EmployeeRequest;
import com.intensedeep.deepexplore.model.Employee;
import com.intensedeep.deepexplore.repository.EmployeeRepository;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@Slf4j
//@RequiredArgsConstructor
public class EmployeeService {

    //private final EmployeeRepository employeeRepository;

    @Autowired
    private EmployeeRepository employeeRepository;

    public void addEmployee(EmployeeData employeeData) {
        Employee employee = Employee.builder()
                .name(employeeData.getName())
                .department(employeeData.getDepartment())
                .salary(employeeData.getSalary())
                .build();

        employeeRepository.save(employee);
        log.info("Employee id - {} saved successfully", employee.getId());
    }

    public void addListOfEmployees(EmployeeRequest employeeRequest) {
        List<Employee> employeeList = employeeRequest.getEmployeeDataList().stream()
                .map(this::mapToObj)
                .toList();

        employeeList.forEach(employeeRepository::save);
        log.info("Total employees saved successfully - {}", employeeList.size());
    }

    private Employee mapToObj(EmployeeData employeeData) {
        return Employee.builder()
                .name(employeeData.getName())
                .department(employeeData.getDepartment())
                .salary(employeeData.getSalary())
                .build();
    }

    public Page<Employee> getAllEmployees(int page, int pageSize, String sortBy, String direction) {
        Sort sort = direction.equalsIgnoreCase("desc") ?
                Sort.by(sortBy).descending() :
                Sort.by(sortBy).ascending();

        Pageable pageable = PageRequest.of(page, pageSize, sort);

        return employeeRepository.findAll(pageable);
    }
}
