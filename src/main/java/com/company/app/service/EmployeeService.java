package com.company.app.service;

import com.company.app.model.Employee;
import java.util.List;

public interface EmployeeService {
    List<Employee> getAllEmployees();
    Employee getEmployeeById(int id);
    void save(Employee employee);
    void delete(Employee employee);
}
