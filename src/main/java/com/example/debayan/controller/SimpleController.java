package com.example.debayan.controller;

import com.example.debayan.model.Employee;
import com.example.debayan.service.EmployeeService;
import lombok.AllArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping(value = "/api/employee", produces = "application/json")
@AllArgsConstructor
public class SimpleController {

    private final EmployeeService employeeService;
    private List<Employee> employees;

    @GetMapping("/get-employees")
    public List<Employee> simpleGet() {
        return employees;
    }

    @PostMapping("/get-employee/{id}")
    public ResponseEntity<Employee> getEmployeeById(@PathVariable String id) {
        Employee employee = employeeService.getEmployeeByID(id, employees);
        if (employee == null) {
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }
        return new ResponseEntity<>(employee, HttpStatus.OK);
    }

    @PutMapping("/put-employee")
    public ResponseEntity<String> simplePut(@RequestBody Employee employee) {
        if (employeeService.checkDuplicate(employee, employees))
            return new ResponseEntity<>(HttpStatus.CONFLICT);
        employees.add(employee);
        return ResponseEntity.ok("Successfully added employee");
    }

    @DeleteMapping("delete-employee/{id}")
    public ResponseEntity<String> simpleDelete(@PathVariable String id) {
        Employee employee = employeeService.getEmployeeByID(id, employees);
        if (employee == null) {
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }
        employees.remove(employee);
        return ResponseEntity.ok("Successfully deleted employee");
    }
}
