package tech.getarrays.employeemanager.Repo;

import org.springframework.data.jpa.repository.JpaRepository;
import tech.getarrays.employeemanager.model.Employee;

import java.util.Optional;

public interface EmployeeRepo extends JpaRepository<Employee, Long> {
    void deleteEmployee(Long id);


    Optional<Employee> findEmployeeById(Long aLong);


}
