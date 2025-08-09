package tech.getarrays.employeemanager.controller;

import org.springframework.web.bind.annotation.*;
import tech.getarrays.employeemanager.model.Employee;
import tech.getarrays.employeemanager.service.EmployeeService;

import java.util.List;

@RestController
@RequestMapping("/api/employees")
public class EmployeeController {

    private  final EmployeeService employeeService;

    // Construtor injection (recommended)
    public  EmployeeController (EmployeeService employeeService) {
        this.employeeService = employeeService;
    }

    // GET /api/employees


    @GetMapping
    public List<Employee> getAllEmployees () {
        return employeeService.getAllEmployees();
    }

    // POST /api/employees
    @PostMapping("/api/employees")
    public  Employee addEmployee(@RequestBody Employee employee) {
        return  employeeService.addEmployee(employee);

    }

}
