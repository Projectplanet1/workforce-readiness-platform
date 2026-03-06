package com.company.workforce.domain.model;

import lombok.*;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

import java.util.List;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@Document(collection = "employees")
public class Employee {
	
		@Id
	    private String id;
	    private String name;
	    private String email;
	    private AvailabilityStatus availabilityStatus;
	    private List<Skill> skills;

}
