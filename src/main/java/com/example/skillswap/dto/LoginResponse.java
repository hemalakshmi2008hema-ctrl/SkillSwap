package com.example.skillswap.dto;

public class LoginResponse {

    private String token;
    private Long userId;
    private String email;
    private String tokenType;

    public LoginResponse(String token, Long userId, String email) {
        this.token = token;
        this.userId = userId;
        this.email = email;
        this.tokenType = "Bearer";
    }

    public String getToken() {
        return token;
    }

    public Long getUserId() {
        return userId;
    }

    public String getEmail() {
        return email;
    }

    public String getTokenType() {
        return tokenType;
    }
}