package com.company.workforce.domain.event;



import com.company.workforce.domain.model.Employee;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
public class EmployeeOnboardedEvent {

    private String employeeId;
    private String name;
    private String email;

    public EmployeeOnboardedEvent() {
    }

    // ✅ Add this constructor
    public EmployeeOnboardedEvent(Employee employee) {
        this.employeeId = employee.getId();
        this.name = employee.getName();
        this.email = employee.getEmail();
    }

    // Getters & Setters

    public String getEmployeeId() {
        return employeeId;
    }

    public void setEmployeeId(String employeeId) {
        this.employeeId = employeeId;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

}
