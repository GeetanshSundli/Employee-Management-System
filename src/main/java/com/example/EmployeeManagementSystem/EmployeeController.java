package com.example.EmployeeManagementSystem;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;

@RestController
public class EmployeeController {

    @Autowired
    private EmployeeService employeeService;
    private List<Employee> employeeList = new ArrayList<>();

    @PostMapping("/employee")
    public void addEmployee(@RequestBody Employee employee){
        employeeService.addEmployee(employee);
    }

    @GetMapping("/employee")
    public List<Employee> getAllEmployees(){
        return employeeService.getAllEmployees();
    }

    @GetMapping("/employee/{id}")
    public Employee getEmployeeById(@PathVariable int id){
        return employeeService.getEmployeeById(id);
    }

    @PutMapping("/employee/{id}")
    public void updateEmployee(@PathVariable int id,
                               @RequestBody Employee updateEmployee){
        employeeService.updateEmployee(id,updateEmployee);
    }

    @DeleteMapping("/employee/{id}")
    public void deleteEmployee(@PathVariable int id){
        employeeService.deleteEmployee(id);
    }

    @GetMapping("/employee/department/{department}")
    public List<Employee> getEmployeesByDepartment(@PathVariable String department){
       return employeeService.getEmployeesByDepartment(department);
    }

    @PutMapping("/employee/salary/{id}")
    public void incrementSalaryByPercentage(@PathVariable int id,@RequestParam int percentage){
        employeeService.IncrementSalaryByPercentage(id,percentage);
    }
}
