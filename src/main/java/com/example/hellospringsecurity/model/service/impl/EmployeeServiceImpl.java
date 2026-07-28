package com.example.hellospringsecurity.model.service.impl;

import com.example.hellospringsecurity.model.entity.Employee;
import com.example.hellospringsecurity.model.repository.IEmployeeRepository;
import com.example.hellospringsecurity.model.service.IEmployeeService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class EmployeeServiceImpl implements IEmployeeService {
    private final IEmployeeRepository  employeeRepository;

    @Override
    public List<Employee> getAllEmployees() {
        return employeeRepository.findAll();
    }
}
