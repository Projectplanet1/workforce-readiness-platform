

package com.company.workforce.service.impl;

import com.company.workforce.domain.model.Employee;
import com.company.workforce.dto.request.EmployeeDTO;
import com.company.workforce.repository.EmployeeRepository;
import com.company.workforce.service.EmployeeService;
import com.company.workforce.domain.event.EmployeeOnboardedEvent;

import com.fasterxml.jackson.databind.ObjectMapper;

import lombok.RequiredArgsConstructor;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;

import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

@Service
@RequiredArgsConstructor
public class EmployeeServiceImpl implements EmployeeService {

    private final EmployeeRepository employeeRepository;
    private final ObjectMapper objectMapper;
    private final KafkaTemplate<String, EmployeeOnboardedEvent> kafkaTemplate;
    


    @Override
    public Mono<Employee> save(EmployeeDTO employeeRequest) {

        Employee employee =
                objectMapper.convertValue(employeeRequest, Employee.class);

        return employeeRepository.save(employee)
                .flatMap(savedEmployee -> {

                    EmployeeOnboardedEvent event =
                            new EmployeeOnboardedEvent(savedEmployee);

                    kafkaTemplate.send(
                            "employee-onboarded-topic1",
                            savedEmployee.getId(),
                            event
                    );

                    return Mono.just(savedEmployee);
                });
    }

    @Override
    public Flux<Employee> findAll() {
        return employeeRepository.findAll();
    }


 

//    public Mono<Employee> save(EmployeeDTO employeeRequest) {
//        Employee employee = Employee.builder()
//                .id(employeeRequest.getId())
//                .name(employeeRequest.getName())
//                .email(employeeRequest.getEmail())
//                .availabilityStatus(employeeRequest.getAvailabilityStatus())
//                .skills(employeeRequest.getSkills())
//                .build();
//
//        return employeeRepository.save(employee)
//                .doOnSuccess(saved -> kafkaTemplate.send(
//                        "employee-onboarded-topic1",
//                        saved.getId(),
//                        new EmployeeOnboardedEvent(saved)
//                ));
//    }


    public Mono<Employee> findById(String id) {
        return employeeRepository.findById(id);
    }
}



