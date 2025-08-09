package tech.getarrays.employeemanager.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import tech.getarrays.employeemanager.Repo.EmployeeRepo;
import tech.getarrays.employeemanager.model.Employee;
import tech.getarrays.employeemanager.exceptions.userNotFoundException;

import java.util.List;
import java.util.UUID;

@Service
public class EmployeeService {
    private final EmployeeRepo employeeRepo;

    @Autowired
    public EmployeeService(EmployeeRepo employeeRepo) {
        this.employeeRepo = employeeRepo;
    }

    public Employee addEployee(Employee employee) {
        employee.setEmployeeCode(UUID.randomUUID().toString());
        return employeeRepo.save(employee);
    }

    public List<Employee> findAllEmployees() {
        return employeeRepo.findAll();
    }

    public Employee findEmployeeById(Long id) {
        return employeeRepo.findEmployeeById(id)
                .orElseThrow(() -> new userNotFoundException("User by id" + id + "was not found"));
    }


    public void deleteEmployee(Long id) {
        employeeRepo.deleteById(id);
        ;
    }

    public List<Employee> getAllEmployees() {

        return List.of();
    }

    public Employee addEmployee(Employee employee) {
        return employeeRepo.save(employee);
    }

}
