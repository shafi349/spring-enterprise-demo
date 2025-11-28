package com.company.app.controller;

import com.company.app.model.Employee;
import com.company.app.service.EmployeeService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import java.util.List;

@Controller
@RequestMapping("/api")

public class EmployeeController {
private static final Logger logger = LoggerFactory.getLogger(EmployeeController.class);
    @Autowired
    private EmployeeService employeeService;
    @GetMapping("/employees")
    @ResponseBody
    public List<Employee> list() {
        logger.info("list");
        return employeeService.getAllEmployees();
    }


    // GET employee by ID
    @GetMapping("/{id}")
    @ResponseBody
    public Employee getEmployeeById(@PathVariable("id") int id) {
        logger.info("getEmployeeById");
        return employeeService.getEmployeeById(id);
    }

    // CREATE employee
    @PostMapping("/create/employee")
    @ResponseBody
    public String createEmployee(@RequestBody Employee employee) {
        logger.info("createEmployee");
        employeeService.save(employee);
        return "Employee created successfully";
    }

    // UPDATE employee
    @PutMapping("update/{id}")
    @ResponseBody
    public String updateEmployee(@PathVariable("id") int id, @RequestBody Employee updatedEmployee) {
        logger.info("updateEmployee");
        Employee existingEmployee = employeeService.getEmployeeById(id);

        if (existingEmployee == null) {
            return "Employee not found";
        }

        // Update fields
        existingEmployee.setName(updatedEmployee.getName());
        existingEmployee.setDepartment(updatedEmployee.getDepartment());
        // Add more fields as needed...
        logger.info("updateEmployee");
        employeeService.save(existingEmployee);
        return "Employee updated successfully";
    }

    // DELETE employee
    @DeleteMapping("delete/{id}")
    @ResponseBody
    public String deleteEmployee(@PathVariable("id") int id) {
        logger.info("deleteEmployee");
        Employee employee = employeeService.getEmployeeById(id);
        if (employee == null) {
            return "Employee not found";
        }

        employeeService.delete(employee);
        return "Employee deleted successfully";
    }
}