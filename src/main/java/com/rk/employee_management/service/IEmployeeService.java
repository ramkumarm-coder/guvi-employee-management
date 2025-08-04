package com.rk.employee_management.service;

import com.rk.employee_management.model.Employee;
import com.rk.employee_management.repository.EmployeeRepository;

import java.util.List;

public interface IEmployeeService {
    Employee addEmployee(Employee employee);
    List<Employee> getAllEmployees();
    Employee findEmployee(String id);

}
