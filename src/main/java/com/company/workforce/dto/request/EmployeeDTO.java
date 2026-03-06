package com.company.workforce.dto.request;

import java.util.List;


import com.company.workforce.domain.model.AvailabilityStatus;
import com.company.workforce.domain.model.Skill;

import lombok.Data;

@Data
public class EmployeeDTO {

	private String id;
    private String name;
    private String email;
    private AvailabilityStatus availabilityStatus;
    private List<Skill> skills;

}
