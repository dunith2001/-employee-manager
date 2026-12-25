package com.example.employee_manager.service;

import com.example.employee_manager.model.Employee;
import com.example.employee_manager.repository.EmployeeRepository;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class EmployeeService {

    private final EmployeeRepository repository;

    public EmployeeService(EmployeeRepository repository) {
        this.repository = repository;
    }

    // READ - Get all employees
    public List<Employee> getAllEmployees() {
        return repository.findAll();
    }

    // READ - Get employee by ID
    public Employee getEmployeeById(Long id) {
        return repository.findById(id)
                .orElseThrow(() ->
                    new IllegalArgumentException(
                        "Employee not found: " + id));
    }

    // CREATE
    public Employee saveEmployee(Employee employee) {
        return repository.save(employee);
    }

    // UPDATE
    public Employee updateEmployee(Long id, Employee employee) {

        Employee existingEmployee = getEmployeeById(id);

        existingEmployee.setFullName(employee.getFullName());
        existingEmployee.setEmail(employee.getEmail());
        existingEmployee.setPhone(employee.getPhone());
        existingEmployee.setDepartment(employee.getDepartment());
        existingEmployee.setSalary(employee.getSalary());

        return repository.save(existingEmployee);
    }

    // DELETE
    public void deleteEmployee(Long id) {
        repository.deleteById(id);
    }

    // Check duplicate email when creating
    public boolean emailExists(String email) {
        return repository.existsByEmail(email);
    }

    // Check duplicate email when updating
    public boolean emailExistsForOtherEmployee(
            String email, Long id) {

        return repository.existsByEmailAndIdNot(email, id);
    }
}
