package com.company.workforce.repository;

import com.company.workforce.domain.model.Skill;
import org.springframework.data.mongodb.repository.ReactiveMongoRepository;

public interface SkillRepository extends ReactiveMongoRepository<Skill, String> {
}
