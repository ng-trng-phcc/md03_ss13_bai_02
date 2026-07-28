package com.example.hellospringsecurity.model.service;

import com.example.hellospringsecurity.model.entity.Employee;

import java.util.List;

public interface IEmployeeService {
    List<Employee> getAllEmployees();
}
