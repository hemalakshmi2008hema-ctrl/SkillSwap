
package com.example.skillswap.controller;

import com.example.skillswap.entity.Skill;
import com.example.skillswap.service.SkillService;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/skills")
public class SkillController {

    private final SkillService skillService;

    public SkillController(SkillService skillService) {
        this.skillService = skillService;
    }

    // Add a new skill
    @PostMapping
    public ResponseEntity<Skill> addSkill(
            @RequestBody Map<String, String> request) {

        String skillName = request.get("skillName");

        Skill skill = skillService.addSkill(skillName);

        return ResponseEntity.status(HttpStatus.CREATED).body(skill);
    }

    // View all skills
    @GetMapping
    public ResponseEntity<List<Skill>> getAllSkills() {

        List<Skill> skills = skillService.getAllSkills();

        return ResponseEntity.ok(skills);
    }
}
