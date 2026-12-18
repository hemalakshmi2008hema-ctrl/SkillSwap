package com.example.skillswap.dto;

import java.util.List;
import java.util.ArrayList;

public class SkillSelectionRequest {

    private List<Long> skillIds;

    public List<Long> getSkillIds() {
        return skillIds;
    }

    public void setSkillIds(List<Long> skillIds) {
        this.skillIds = skillIds;
    }
}