package com.company.workforce.controller;

import com.company.workforce.domain.model.Employee;
import com.company.workforce.dto.request.EmployeeDTO;
import com.company.workforce.service.EmployeeService;

import lombok.AllArgsConstructor;
import lombok.RequiredArgsConstructor;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.*;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

import java.time.Duration;

@RestController
@RequestMapping("/api/employees")
public class EmployeeController {

	@Autowired
    private EmployeeService employeeService;

    @GetMapping
    public Flux<Employee> getAll() {
        return employeeService.findAll();
    }

    @PostMapping
    public Mono<Employee> create(@RequestBody EmployeeDTO employee) {
        return employeeService.save(employee);
    }
    
    @GetMapping("/{id}")
    public Mono<Employee> getById(@PathVariable String id) {
        return employeeService.findById(id);
    }


	
	  @PostMapping("/{id}/skill") public Mono<Employee> addSkill(@PathVariable
	  String id, @RequestParam String skillName, @RequestParam String level) {
	  return null;
			//  employeeService.addSkill(id, skillName, level); 
	  
	  }
	  

	  
	  @GetMapping(value = "/stream", produces = MediaType.TEXT_EVENT_STREAM_VALUE)
	  public Flux<Employee> streamEmployees() { 
		  
		  return employeeService.findAll()
				  .repeat()  // repeat for demo
				  .delayElements(Duration.ofSeconds(2));
	   
	  }
	 
}
