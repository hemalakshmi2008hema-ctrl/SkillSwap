
package com.example.skillswap.controller;

import com.example.skillswap.dto.ProfileResponse;
import com.example.skillswap.dto.UpdateProfileRequest;
import com.example.skillswap.service.ProfileService;

import jakarta.validation.Valid;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/profile")
public class ProfileController {

    private final ProfileService profileService;

    public ProfileController(ProfileService profileService) {
        this.profileService = profileService;
    }

    // View my profile
    @GetMapping
    public ResponseEntity<ProfileResponse> getMyProfile() {

        ProfileResponse response = profileService.getMyProfile();

        return ResponseEntity.ok(response);
    }

    // Update my profile
    @PutMapping
    public ResponseEntity<ProfileResponse> updateMyProfile(
            @Valid @RequestBody UpdateProfileRequest request) {

        ProfileResponse response =
                profileService.updateMyProfile(request);

        return ResponseEntity.ok(response);
    }
}
