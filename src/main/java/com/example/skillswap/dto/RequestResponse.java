
package com.example.skillswap.dto;

import com.example.skillswap.entity.RequestStatus;
import java.time.LocalDateTime;

public class RequestResponse {

    private Long requestId;
    private Long userId;
    private String fullName;
    private String email;
    private RequestStatus status;
    private LocalDateTime createdAt;

    public RequestResponse(
            Long requestId,
            Long userId,
            String fullName,
            String email,
            RequestStatus status,
            LocalDateTime createdAt) {

        this.requestId = requestId;
        this.userId = userId;
        this.fullName = fullName;
        this.email = email;
        this.status = status;
        this.createdAt = createdAt;
    }

    public Long getRequestId() { return requestId; }
    public Long getUserId() { return userId; }
    public String getFullName() { return fullName; }
    public String getEmail() { return email; }
    public RequestStatus getStatus() { return status; }
    public LocalDateTime getCreatedAt() { return createdAt; }
}
