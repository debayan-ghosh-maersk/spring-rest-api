package com.example.debayan.service;

import com.example.debayan.model.Employee;
import com.example.debayan.repository.EmployeeRepository;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@AllArgsConstructor
public class EmployeeService {

    private EmployeeRepository employeeRepository;

    public List<Employee> getAllEmployee() {
        return employeeRepository.findAll();
    }

    public Employee getEmployeeByID(Long id) {
        return employeeRepository.findById(id).orElse(null);
    }

    public boolean checkDuplicate(Employee employee) {
        return employeeRepository.findById(employee.getId()).isPresent();
    }
}
