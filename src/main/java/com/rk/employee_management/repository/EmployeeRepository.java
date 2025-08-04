package com.rk.employee_management.repository;

import com.rk.employee_management.model.Employee;
import org.springframework.data.mongodb.repository.MongoRepository;

public interface EmployeeRepository  extends MongoRepository<Employee, String> {
}
