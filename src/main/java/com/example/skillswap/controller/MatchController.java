
package com.example.skillswap.controller;

import com.example.skillswap.dto.MatchResponse;
import com.example.skillswap.service.MatchService;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/matches")
public class MatchController {

    private final MatchService matchService;

    public MatchController(MatchService matchService) {
        this.matchService = matchService;
    }

    @GetMapping
    public ResponseEntity<List<MatchResponse>> findMatches() {

        List<MatchResponse> matches = matchService.findMatches();

        return ResponseEntity.ok(matches);
    }
}
