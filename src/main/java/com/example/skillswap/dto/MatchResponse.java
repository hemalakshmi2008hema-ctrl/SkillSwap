
package com.example.skillswap.dto;

import java.util.List;

public class MatchResponse {

    private Long userId;
    private String fullName;
    private String email;
    private List<String> theyCanTeach;
    private List<String> theyWantToLearn;

    public MatchResponse(
            Long userId,
            String fullName,
            String email,
            List<String> theyCanTeach,
            List<String> theyWantToLearn) {

        this.userId = userId;
        this.fullName = fullName;
        this.email = email;
        this.theyCanTeach = theyCanTeach;
        this.theyWantToLearn = theyWantToLearn;
    }

    public Long getUserId() { return userId; }
    public String getFullName() { return fullName; }
    public String getEmail() { return email; }
    public List<String> getTheyCanTeach() { return theyCanTeach; }
    public List<String> getTheyWantToLearn() { return theyWantToLearn; }
}

