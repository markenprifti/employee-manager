package com.example.employeemanagerapp.repository;

import com.example.employeemanagerapp.model.Employee;
import org.springframework.data.jpa.repository.JpaRepository;

public interface EmployeeRepository extends JpaRepository<Employee, Long> {
}
