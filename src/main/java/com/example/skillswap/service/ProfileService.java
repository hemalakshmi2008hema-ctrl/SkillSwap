
package com.example.skillswap.service;

import com.example.skillswap.dto.ProfileResponse;
import com.example.skillswap.dto.UpdateProfileRequest;
import com.example.skillswap.entity.User;
import com.example.skillswap.repository.UserRepository;

import org.springframework.stereotype.Service;
import org.springframework.security.core.context.SecurityContextHolder;

@Service
public class ProfileService {

    private final UserRepository userRepository;

    public ProfileService(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    // Get logged-in user's profile
    public ProfileResponse getMyProfile() {

        String email = SecurityContextHolder
                .getContext()
                .getAuthentication()
                .getName();

        User user = userRepository.findByEmail(email)
                .orElseThrow(() -> new RuntimeException("User not found"));

        return new ProfileResponse(
                user.getId(),
                user.getFullName(),
                user.getEmail(),
                user.getCollegeName(),
                user.getDepartment(),
                user.getYearOfStudy()
        );
    }

    // Update logged-in user's profile
    public ProfileResponse updateMyProfile(UpdateProfileRequest request) {

        String email = SecurityContextHolder
                .getContext()
                .getAuthentication()
                .getName();

        User user = userRepository.findByEmail(email)
                .orElseThrow(() -> new RuntimeException("User not found"));

        user.setFullName(request.getFullName());
        user.setCollegeName(request.getCollegeName());
        user.setDepartment(request.getDepartment());
        user.setYearOfStudy(request.getYearOfStudy());

        User updatedUser = userRepository.save(user);

        return new ProfileResponse(
                updatedUser.getId(),
                updatedUser.getFullName(),
                updatedUser.getEmail(),
                updatedUser.getCollegeName(),
                updatedUser.getDepartment(),
                updatedUser.getYearOfStudy()
        );
    }
}
