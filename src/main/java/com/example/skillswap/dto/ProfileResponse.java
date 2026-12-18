package com.example.skillswap.dto;

public class ProfileResponse {

    private Long id;
    private String fullName;
    private String email;
    private String collegeName;
    private String department;
    private Integer yearOfStudy;

    public ProfileResponse(Long id, String fullName, String email,
                           String collegeName, String department,
                           Integer yearOfStudy) {
        this.id = id;
        this.fullName = fullName;
        this.email = email;
        this.collegeName = collegeName;
        this.department = department;
        this.yearOfStudy = yearOfStudy;
    }

    public Long getId() {
        return id;
    }

    public String getFullName() {
        return fullName;
    }

    public String getEmail() {
        return email;
    }

    public String getCollegeName() {
        return collegeName;
    }

    public String getDepartment() {
        return department;
    }

    public Integer getYearOfStudy() {
        return yearOfStudy;
    }
}