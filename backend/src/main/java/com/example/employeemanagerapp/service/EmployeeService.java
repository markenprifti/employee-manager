package com.example.employeemanagerapp.service;

import com.example.employeemanagerapp.exception.UserNotFoundException;
import com.example.employeemanagerapp.model.Employee;
import com.example.employeemanagerapp.repository.EmployeeRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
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
        Long id = pModel.getId();
        if (id == null || !this.repository.existsById(id)) {
            throw new UserNotFoundException("Employee with id " + id + " not found");
        }
        return this.repository.save(pModel);
    }

    public Employee findById(Long id){
        return this.repository.findById(id)
            .orElseThrow(() -> new UserNotFoundException("Employee with id " + id + " not found"));
    }

    public void delete(Long id) {
        if (!this.repository.existsById(id)) {
            throw new UserNotFoundException("Employee with id " + id + " not found");
        }
        this.repository.deleteById(id);
    }
}
