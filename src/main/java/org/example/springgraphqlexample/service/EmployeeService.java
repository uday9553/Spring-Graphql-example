package org.example.springgraphqlexample.service;

import jakarta.persistence.EntityManagerFactory;
import java.time.Duration;
import java.util.List;
import org.example.springgraphqlexample.dao.EmployeeRepo;
import org.example.springgraphqlexample.entity.Employee;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import reactor.core.publisher.Flux;

@Service
public class EmployeeService {

    EmployeeRepo employeeRepo;
    EntityManagerFactory entityManagerFactory;

    @Autowired
    public EmployeeService(EmployeeRepo employeeRepo, EntityManagerFactory entityManagerFactory) {
        this.employeeRepo = employeeRepo;
        this.entityManagerFactory = entityManagerFactory;
    }

    public List<Employee> getAllEmployeesFromDB() {
        return employeeRepo.findAll();
    }

    public List<Employee> getAllEmployeesByFirstName(String firstName) {
        return employeeRepo.findAllByFirstName(firstName);
    }

    public Employee UpdateEmployee(long id, String lastName) {
        Employee employee =
                employeeRepo.findById(id)
                        .orElseThrow(() -> new RuntimeException("Employee with id " + id + " does not exist"));
        employee.setLastName(lastName);
        return employeeRepo.save(employee);
    }

    public Flux<Employee> getAllEmployeesStream() {
        List<Employee> employees = employeeRepo.findAll();
        // Convert list to Flux and emit each employee with a delay to simulate streaming
        return Flux.fromIterable(employees);
    }
}
