package com.company.app.dao;

import com.company.app.model.Employee;
import java.util.List;

public interface EmployeeDao {
    void save(Employee employee);
    Employee findById(int id);
    List<Employee> findAll();
    void delete(Employee employee);
}
