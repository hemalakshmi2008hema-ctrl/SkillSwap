
package com.example.skillswap.service;

import com.example.skillswap.entity.Skill;
import com.example.skillswap.repository.SkillRepository;

import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class SkillService {

    private final SkillRepository skillRepository;

    public SkillService(SkillRepository skillRepository) {
        this.skillRepository = skillRepository;
    }

    // Add a new skill
    public Skill addSkill(String skillName) {

        if (skillRepository.findBySkillName(skillName).isPresent()) {
            throw new RuntimeException("Skill already exists");
        }

        Skill skill = new Skill();
        skill.setSkillName(skillName);

        return skillRepository.save(skill);
    }

    // Get all available skills
    public List<Skill> getAllSkills() {
        return skillRepository.findAll();
    }
}
