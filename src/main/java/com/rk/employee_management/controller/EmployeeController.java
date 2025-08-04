package com.rk.employee_management.controller;

import com.rk.employee_management.model.Employee;
import com.rk.employee_management.repository.EmployeeRepository;
import com.rk.employee_management.service.IEmployeeService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/employees")
public class EmployeeController {

    private final IEmployeeService service;

    public EmployeeController(IEmployeeService service) {
        this.service = service;
    }

    @PostMapping("/add")
    public Employee addEmployee(@RequestBody Employee employee) {
        return service.addEmployee(employee);
    }

    @GetMapping("/displayAll")
    public List<Employee> displayAll() {
        return service.getAllEmployees();
    }

    @GetMapping("/display/{id}")
    public Employee display(@PathVariable String id) {
        return service.findEmployee(id);
    }
}
