
package com.example.skillswap.controller;

import com.example.skillswap.dto.SkillSelectionRequest;
import com.example.skillswap.entity.Skill;
import com.example.skillswap.service.UserSkillService;

import jakarta.validation.Valid;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/skills")
public class UserSkillController {

    private final UserSkillService userSkillService;

    public UserSkillController(UserSkillService userSkillService) {
        this.userSkillService = userSkillService;
    }

    // Add teaching skills
    @PutMapping("/teaching")
    public ResponseEntity<List<Skill>> addTeachingSkills(
            @RequestBody SkillSelectionRequest request) {

        return ResponseEntity.ok(
                userSkillService.addTeachingSkills(request)
        );
    }

    // Add learning skills
    @PutMapping("/learning")
    public ResponseEntity<List<Skill>> addLearningSkills(
            @RequestBody SkillSelectionRequest request) {

        return ResponseEntity.ok(
                userSkillService.addLearningSkills(request)
        );
    }

    // View teaching skills
    @GetMapping("/teaching")
    public ResponseEntity<List<Skill>> getTeachingSkills() {
        return ResponseEntity.ok(
                userSkillService.getTeachingSkills()
        );
    }

    // View learning skills
    @GetMapping("/learning")
    public ResponseEntity<List<Skill>> getLearningSkills() {
        return ResponseEntity.ok(
                userSkillService.getLearningSkills()
        );
    }

    // Remove teaching skill
    @DeleteMapping("/teaching/{skillId}")
    public ResponseEntity<Void> removeTeachingSkill(
            @PathVariable Long skillId) {

        userSkillService.removeTeachingSkill(skillId);
        return ResponseEntity.noContent().build();
    }

    // Remove learning skill
    @DeleteMapping("/learning/{skillId}")
    public ResponseEntity<Void> removeLearningSkill(
            @PathVariable Long skillId) {

        userSkillService.removeLearningSkill(skillId);
        return ResponseEntity.noContent().build();
    }
}
