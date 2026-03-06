package com.company.workforce.domain.model;

import java.util.Objects;

import lombok.*;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class Skill {
		
	  	private String skillId;
	    private String skillName;
	    private String level; // e.g., Beginner, Intermediate, Expert
	    
//		public String getSkillId() {
//			return skillId;
//		}
//		public void setSkillId(String skillId) {
//			this.skillId = skillId;
//		}
//		public String getSkillName() {
//			return skillName;
//		}
//		public void setSkillName(String skillName) {
//			this.skillName = skillName;
//		}
//		public String getLevel() {
//			return level;
//		}
//		public void setLevel(String level) {
//			this.level = level;
//		}
//		@Override
//		public int hashCode() {
//			return Objects.hash(level, skillId, skillName);
//		}
//		@Override
//		public boolean equals(Object obj) {
//			if (this == obj)
//				return true;
//			if (obj == null)
//				return false;
//			if (getClass() != obj.getClass())
//				return false;
//			Skill other = (Skill) obj;
//			return Objects.equals(level, other.level) && Objects.equals(skillId, other.skillId)
//					&& Objects.equals(skillName, other.skillName);
//		}
		
		
}
