package com.bharath.springdatarest.employee.repos;

import com.bharath.springdatarest.employee.entities.Employee;
import org.springframework.data.jpa.repository.JpaRepository;

public interface EmployeeRepository extends JpaRepository<Employee, Long> {

}
