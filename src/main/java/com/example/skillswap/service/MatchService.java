
package com.example.skillswap.service;

import com.example.skillswap.dto.MatchResponse;
import com.example.skillswap.entity.User;
import com.example.skillswap.repository.UserRepository;

import org.springframework.stereotype.Service;
import org.springframework.security.core.context.SecurityContextHolder;

import java.util.List;
import java.util.ArrayList;

@Service
public class MatchService {

    private final UserRepository userRepository;

    public MatchService(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    public List<MatchResponse> findMatches() {

        String email = SecurityContextHolder
                .getContext()
                .getAuthentication()
                .getName();

        User currentUser = userRepository.findByEmail(email)
                .orElseThrow(() -> new RuntimeException("User not found"));

        List<User> allUsers = userRepository.findAll();

        List<MatchResponse> matches = new ArrayList<>();

        for (User otherUser : allUsers) {

            // Don't match the logged-in user with themselves
            if (otherUser.getId().equals(currentUser.getId())) {
                continue;
            }

            // Skills the current user can teach and the other user wants
            List<String> theyCanTeach = currentUser.getTeachingSkills()
                    .stream()
                    .filter(skill -> otherUser.getLearningSkills().contains(skill))
                    .map(skill -> skill.getSkillName())
                    .toList();

            // Skills the other user can teach and the current user wants
            List<String> theyWantToLearn = currentUser.getLearningSkills()
                    .stream()
                    .filter(skill -> otherUser.getTeachingSkills().contains(skill))
                    .map(skill -> skill.getSkillName())
                    .toList();

            // Both directions must have at least one matching skill
            if (!theyCanTeach.isEmpty() && !theyWantToLearn.isEmpty()) {

                matches.add(new MatchResponse(
                        otherUser.getId(),
                        otherUser.getFullName(),
                        null,
                        theyWantToLearn,
                        theyCanTeach
                ));
            }
        }

        return matches;
    }
}
