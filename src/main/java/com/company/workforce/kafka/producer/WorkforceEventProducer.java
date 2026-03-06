package com.company.workforce.kafka.producer;

import com.company.workforce.domain.event.EmployeeOnboardedEvent;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Component;

@Component
public class WorkforceEventProducer {

    private final KafkaTemplate<String, EmployeeOnboardedEvent> kafkaTemplate;

    public WorkforceEventProducer(
            KafkaTemplate<String, EmployeeOnboardedEvent> kafkaTemplate) {
        this.kafkaTemplate = kafkaTemplate;
    }

    public void publishEmployeeOnboarded(EmployeeOnboardedEvent event) {
        kafkaTemplate.send("employee-onboarded", event.getEmployeeId(), event);
    }
}