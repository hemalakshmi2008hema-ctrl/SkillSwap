
package com.example.skillswap.service;

import com.example.skillswap.dto.SkillSelectionRequest;
import com.example.skillswap.entity.Skill;
import com.example.skillswap.entity.User;
import com.example.skillswap.repository.SkillRepository;
import com.example.skillswap.repository.UserRepository;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.security.core.context.SecurityContextHolder;

import java.util.List;

@Service
public class UserSkillService {

    private final UserRepository userRepository;
    private final SkillRepository skillRepository;

    public UserSkillService(
            UserRepository userRepository,
            SkillRepository skillRepository) {
        this.userRepository = userRepository;
        this.skillRepository = skillRepository;
    }

    private User getLoggedInUser() {
        String email = SecurityContextHolder
                .getContext()
                .getAuthentication()
                .getName();

        return userRepository.findByEmail(email)
                .orElseThrow(() -> new RuntimeException("User not found"));
    }

    @Transactional
    public List<Skill> addTeachingSkills(SkillSelectionRequest request) {
        User user = getLoggedInUser();

        for (Long skillId : request.getSkillIds()) {
            Skill skill = skillRepository.findById(skillId)
                    .orElseThrow(() -> new RuntimeException("Skill not found"));

            user.getTeachingSkills().add(skill);
        }

        userRepository.save(user);

        return List.copyOf(user.getTeachingSkills());
    }

    @Transactional
    public List<Skill> addLearningSkills(SkillSelectionRequest request) {
        User user = getLoggedInUser();

        for (Long skillId : request.getSkillIds()) {
            Skill skill = skillRepository.findById(skillId)
                    .orElseThrow(() -> new RuntimeException("Skill not found"));

            user.getLearningSkills().add(skill);
        }

        userRepository.save(user);

        return List.copyOf(user.getLearningSkills());
    }

    public List<Skill> getTeachingSkills() {
        return List.copyOf(getLoggedInUser().getTeachingSkills());
    }

    public List<Skill> getLearningSkills() {
        return List.copyOf(getLoggedInUser().getLearningSkills());
    }
    @Transactional
    public void removeTeachingSkill(Long skillId) {
        User user = getLoggedInUser();

        Skill skill = skillRepository.findById(skillId)
                .orElseThrow(() -> new RuntimeException("Skill not found"));

        user.getTeachingSkills().remove(skill);
    }

    @Transactional
    public void removeLearningSkill(Long skillId) {
        User user = getLoggedInUser();

        Skill skill = skillRepository.findById(skillId)
                .orElseThrow(() -> new RuntimeException("Skill not found"));

        user.getLearningSkills().remove(skill);
    }
}
