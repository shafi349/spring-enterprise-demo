package com.company.app.dao.impl;

import com.company.app.dao.AbstractDao;
import com.company.app.dao.EmployeeDao;
import com.company.app.model.Employee;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public class EmployeeDaoImpl extends AbstractDao<Integer, Employee> implements EmployeeDao {

    @Override
    public void save(Employee employee) {
        super.save(employee);
    }

    @Override
    public Employee findById(int id) {
        return super.findById(id);
    }

    @Override
    public List<Employee> findAll() {
        return super.findAll();
    }

    @Override
    public void delete(Employee employee) {
        super.delete(employee);
    }
}
