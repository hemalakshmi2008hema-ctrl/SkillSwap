
package com.example.skillswap.repository;

import com.example.skillswap.entity.ExchangeRequest;
import com.example.skillswap.entity.RequestStatus;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

public interface ExchangeRequestRepository
        extends JpaRepository<ExchangeRequest, Long> {
        boolean existsBySenderIdAndReceiverIdAndStatus(
            Long senderId,
            Long receiverId,
            com.example.skillswap.entity.RequestStatus status
        );

        List<ExchangeRequest> findBySenderId(Long senderId);

        List<ExchangeRequest> findByReceiverId(Long receiverId);
        List<ExchangeRequest> findBySenderIdAndStatus(
            Long senderId,
            RequestStatus status
        );

        List<ExchangeRequest> findByReceiverIdAndStatus(
            Long receiverId,
            RequestStatus status
        );
}
