package org.example.springgraphqlexample.dao;

import java.util.List;
import org.example.springgraphqlexample.entity.Employee;
import org.springframework.data.domain.Limit;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface EmployeeRepo extends JpaRepository<Employee,Long> {
    List<Employee> findAllByFirstName(String firstName);
}