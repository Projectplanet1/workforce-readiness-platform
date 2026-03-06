package com.company.workforce.service;

import com.company.workforce.domain.model.Employee;
import com.company.workforce.dto.request.EmployeeDTO;

import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

public interface EmployeeService {
    Mono<Employee> save(EmployeeDTO employee);
  //  Mono<Employee> updateAvailability(String employeeId, String status);
    Flux<Employee> findAll();
    Mono<Employee> findById(String id);
}