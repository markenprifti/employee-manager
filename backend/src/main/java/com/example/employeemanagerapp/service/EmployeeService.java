package com.example.employeemanagerapp.service;

import com.example.employeemanagerapp.exception.UserNotFoundException;
import com.example.employeemanagerapp.model.Employee;
import com.example.employeemanagerapp.repository.EmployeeRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Service
public class EmployeeService {

    private final EmployeeRepository repository;

    @Autowired
    public EmployeeService(EmployeeRepository repository) {
        this.repository = repository;
    }

    public Employee add(Employee pModel) {
        pModel.setId(null);
        pModel.setEmployeeCode(UUID.randomUUID().toString());
        return this.repository.save(pModel);
    }

    public List<Employee> findAllEmployee() {
        return this.repository.findAll();
    }

    public Employee update(Employee pModel) {
        return this.repository.save(pModel);
    }

    public Employee findById(Long id){
        return this.repository.findById(id)
            .orElseThrow(() -> new UserNotFoundException("Employee with id " + id + " not found"));
    }

    public ResponseEntity<String> delete(Long id) {
        Optional<Employee> employee = this.repository.findById(id);
        if (employee.isPresent()) {
            this.repository.deleteById(id);
            return new ResponseEntity<>("Employee deleted", HttpStatus.OK);
        } else {
            return new ResponseEntity<>("Not found", HttpStatus.NOT_FOUND);
        }
    }

}
