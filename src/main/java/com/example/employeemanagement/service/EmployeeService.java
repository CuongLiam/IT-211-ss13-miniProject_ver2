package com.example.employeemanagement.service;

import com.example.employeemanagement.exception.EmployeeNotFoundException;
import com.example.employeemanagement.model.Employee;
import com.example.employeemanagement.repository.EmployeeRepository;
import org.slf4j.LoggerFactory;
import org.slf4j.Logger;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class EmployeeService {
    private static final Logger logger = LoggerFactory.getLogger(EmployeeService.class);

    private final EmployeeRepository employeeRepository;

    public EmployeeService(EmployeeRepository employeeRepository){
        this.employeeRepository = employeeRepository;
    }

    public List<Employee> getAllEmployees(){
        try {
            return employeeRepository.findAll();
        } catch (Exception exception){
            logger.error("Error while getting all employees", exception);
            throw exception;
        }
    }

    public Employee getEmployeeById(Long id){
        return employeeRepository.findById(id)
                .orElseThrow(() -> {
                    logger.warn("Employee not found with id: {}", id);
                    return new EmployeeNotFoundException(id);
                });
    }

    public Employee addEmployee(Employee employee){
        try{
            employee.setId(null);
            return employeeRepository.save(employee);
        } catch (Exception exception){
            logger.error("Error while adding employee", exception);
            throw exception;
        }
    }

    public Employee updateEmployee(Long id, Employee newEmployee) {
        try {
            Employee existingEmployee = getEmployeeById(id);

            existingEmployee.setFullName(newEmployee.getFullName());
            existingEmployee.setDepartment(newEmployee.getDepartment());
            existingEmployee.setSalary(newEmployee.getSalary());

            return employeeRepository.save(existingEmployee);
        } catch (EmployeeNotFoundException exception) {
            throw exception;
        } catch (Exception exception) {
            logger.error("Error while updating employee with id: {}", id, exception);
            throw exception;
        }
    }

    public void deleteEmployee(Long id) {
        try {
            Employee employee = getEmployeeById(id);
            employeeRepository.delete(employee);
        } catch (EmployeeNotFoundException exception) {
            throw exception;
        } catch (Exception exception) {
            logger.error("Error while deleting employee with id: {}", id, exception);
            throw exception;
        }
    }

}
