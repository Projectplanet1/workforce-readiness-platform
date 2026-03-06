package com.company.workforce.kafka.consumer;

import com.company.workforce.domain.event.AvailabilityChangedEvent;
import com.company.workforce.domain.event.EmployeeOnboardedEvent;
import com.company.workforce.domain.event.SkillUpdatedEvent;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Component;

@Component
public class WorkforceEventConsumer {

    @KafkaListener(topics = "employee-onboarded", groupId = "workforce-group", containerFactory = "kafkaListenerContainerFactory")
    public void handleEmployeeOnboarded(EmployeeOnboardedEvent event) {
        System.out.println("Received Employee Onboarded: " + event);
        // TODO: update dashboards, cache, or analytics system
    }

    @KafkaListener(topics = "skill-updated", groupId = "workforce-group", containerFactory = "kafkaListenerContainerFactory")
    public void handleSkillUpdated(SkillUpdatedEvent event) {
        System.out.println("Received Skill Updated: " + event);
        // TODO: update skill maps, dashboards, or notifications
    }

    @KafkaListener(topics = "availability-changed", groupId = "workforce-group", containerFactory = "kafkaListenerContainerFactory")
    public void handleAvailabilityChanged(AvailabilityChangedEvent event) {
        System.out.println("Received Availability Changed: " + event);
        // TODO: update staffing dashboards, live queries
    }
}