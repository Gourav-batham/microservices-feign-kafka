package sample.feignclient.employeeservice.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import sample.feignclient.employeeservice.entitiy.Employee;

public interface EmployeeRepo extends JpaRepository<Employee, Integer> {
}
