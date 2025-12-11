package org.example.springgraphqlexample.controller;

import java.util.List;
import org.example.springgraphqlexample.entity.Employee;
import org.example.springgraphqlexample.service.EmployeeService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.graphql.data.method.annotation.Argument;
import org.springframework.graphql.data.method.annotation.MutationMapping;
import org.springframework.graphql.data.method.annotation.QueryMapping;
import org.springframework.graphql.data.method.annotation.SubscriptionMapping;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;
import reactor.core.publisher.Flux;


@CrossOrigin(origins = "*")
@Controller
public class EmployeeResource {

    EmployeeService employeeService;

    @Autowired
    public EmployeeResource(EmployeeService employeeService) {
        this.employeeService = employeeService;
    }

    @QueryMapping
    public List<Employee> getAllEmployees() {
        return employeeService.getAllEmployeesFromDB();
    }

    @QueryMapping
    public List<Employee> getAllEmployeesByName(@Argument String firstName) {
        return employeeService.getAllEmployeesByFirstName(firstName);
    }

    @MutationMapping
    public Employee updateEmployee(@Argument long employeeId, @Argument String lastName) {
        return employeeService.UpdateEmployee(employeeId, lastName);
    }


    @MutationMapping
    public List<Employee> getAllEmployeesUsingMutation() {
        return employeeService.getAllEmployeesFromDB();
    }


    @SubscriptionMapping
    public Flux<Employee> getAllEmployeesUsingStream() {
        return employeeService.getAllEmployeesStream();
    }
}