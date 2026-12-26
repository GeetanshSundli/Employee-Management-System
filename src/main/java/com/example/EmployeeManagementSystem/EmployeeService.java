package com.example.EmployeeManagementSystem;


import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class EmployeeService {

    @Autowired
    private EmployeeRepository employeeRepository;

    public void addEmployee(Employee employee){
        employeeRepository.save(employee);
    }

    public List<Employee> getAllEmployees(){
        return employeeRepository.findAll();
    }

    public Employee getEmployeeById(int id){
        Optional<Employee> optionalEmployee = employeeRepository.findById(id);
        return optionalEmployee.orElse(null);
    }

    public void updateEmployee(int id, Employee updatedEmployee){

        Optional<Employee> employeeOptional = employeeRepository.findById(id);

        if(employeeOptional.isPresent()){
            Employee employee = employeeOptional.get();
            employee.setDepartment(updatedEmployee.getDepartment());
            employee.setName(updatedEmployee.getName());
            employee.setSalary(updatedEmployee.getSalary());

            employeeRepository.save(employee);
        }
        else{
            System.out.println("Employee Not Found");
        }
    }

    public void deleteEmployee(int id){
        employeeRepository.deleteById(id);
    }

    public List<Employee> getEmployeesByDepartment(String Department){
        return employeeRepository.findByDepartment(Department);
    }

    public void IncrementSalaryByPercentage(int id, int percentage){
        Optional<Employee> employeeOptional = employeeRepository.findById(id);
        if(employeeOptional.isPresent()){
            Employee employee = employeeOptional.get();
            double currentSalary = employee.getSalary();
            double increment = percentage*currentSalary/100;
            employee.setSalary(currentSalary+increment);
            employeeRepository.save(employee);
        }
        else{
            System.out.println("Employee not found");
        }
    }
}
