package com.example.debayan.service;

import com.example.debayan.model.Employee;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@AllArgsConstructor
public class EmployeeService {

    public Employee getEmployeeByID(String id, List<Employee> employeeList) {
        for(Employee employee:employeeList){
            if(employee.getId().equals(id)){
                return employee;
            }
        }
        return null;
    }

    public boolean checkDuplicate(Employee employee, List<Employee> employeeList) {
        for(Employee emp:employeeList){
            if(employee.getId().equals(emp.getId())){
                return true;
            }
        }
        return false;
    }
}
