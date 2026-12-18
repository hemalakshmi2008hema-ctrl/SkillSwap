
package com.example.skillswap.service;


import com.example.skillswap.dto.RequestResponse;
import com.example.skillswap.dto.SendRequest;
import com.example.skillswap.entity.ExchangeRequest;
import com.example.skillswap.entity.RequestStatus;
import com.example.skillswap.entity.User;
import com.example.skillswap.repository.ExchangeRequestRepository;
import com.example.skillswap.repository.UserRepository;

import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

import org.springframework.security.core.context.SecurityContextHolder;

@Service
public class ExchangeRequestService {

    private final ExchangeRequestRepository requestRepository;
    private final UserRepository userRepository;

    public ExchangeRequestService(
            ExchangeRequestRepository requestRepository,
            UserRepository userRepository) {
        this.requestRepository = requestRepository;
        this.userRepository = userRepository;
    }

    public String sendRequest(SendRequest request) {

        String email = SecurityContextHolder
                .getContext()
                .getAuthentication()
                .getName();

        User sender = userRepository.findByEmail(email)
                .orElseThrow(() -> new RuntimeException("User not found"));

        User receiver = userRepository.findById(request.getReceiverId())
                .orElseThrow(() -> new RuntimeException("Receiver not found"));

        if (sender.getId().equals(receiver.getId())) {
            throw new RuntimeException("You cannot send a request to yourself");
        }

        
        if (requestRepository.existsBySenderIdAndReceiverIdAndStatus(
                sender.getId(),
                receiver.getId(),
                RequestStatus.ACCEPTED)) {

            throw new RuntimeException("Request already accepted");
        }
        if (requestRepository.existsBySenderIdAndReceiverIdAndStatus(
                sender.getId(),
                receiver.getId(),
                RequestStatus.PENDING)) {

            throw new RuntimeException("Request already pending");
        }
        ExchangeRequest exchangeRequest = new ExchangeRequest();

        exchangeRequest.setSender(sender);
        exchangeRequest.setReceiver(receiver);

        requestRepository.save(exchangeRequest);

        return "Exchange request sent successfully";
    }

    public List<RequestResponse> getSentRequests() {

        User currentUser = getLoggedInUser();

        return requestRepository.findBySenderId(currentUser.getId())
                .stream()
                .map(request -> new RequestResponse(
                        request.getId(),
                        request.getReceiver().getId(),
                        request.getReceiver().getFullName(),
                        request.getStatus() == RequestStatus.ACCEPTED? request.getReceiver().getEmail(): null,
                        request.getStatus(),
                        request.getCreatedAt()
                ))
                .toList();
    }

    public List<RequestResponse> getReceivedRequests() {

        User currentUser = getLoggedInUser();

        return requestRepository.findByReceiverId(currentUser.getId())
                .stream()
                .map(request -> new RequestResponse(
                        request.getId(),
                        request.getSender().getId(),
                        request.getSender().getFullName(),
                        request.getStatus() == RequestStatus.ACCEPTED? request.getSender().getEmail(): null,
                        request.getStatus(),
                        request.getCreatedAt()
                ))
                .toList();
    }
    private User getLoggedInUser() {

        String email = SecurityContextHolder
                .getContext()
                .getAuthentication()
                .getName();

        return userRepository.findByEmail(email)
                .orElseThrow(() -> new RuntimeException("User not found"));
    }


    public String acceptRequest(Long requestId) {

        User currentUser = getLoggedInUser();

        ExchangeRequest request = requestRepository.findById(requestId)
                .orElseThrow(() -> new RuntimeException("Request not found"));

        if (!request.getReceiver().getId().equals(currentUser.getId())) {
            throw new RuntimeException("You are not allowed to accept this request");
        }

        if (request.getStatus() != RequestStatus.PENDING) {
            throw new RuntimeException("Request is not pending");
        }

        request.setStatus(RequestStatus.ACCEPTED);
        requestRepository.save(request);

        return "Exchange request accepted";
    }

    public String rejectRequest(Long requestId) {

        User currentUser = getLoggedInUser();

        ExchangeRequest request = requestRepository.findById(requestId)
                .orElseThrow(() -> new RuntimeException("Request not found"));

        if (!request.getReceiver().getId().equals(currentUser.getId())) {
            throw new RuntimeException("You are not allowed to reject this request");
        }

        if (request.getStatus() != RequestStatus.PENDING) {
            throw new RuntimeException("Request is not pending");
        }

        request.setStatus(RequestStatus.REJECTED);
        requestRepository.save(request);

        return "Exchange request rejected";
    }

    public String cancelRequest(Long requestId) {

        User currentUser = getLoggedInUser();

        ExchangeRequest request = requestRepository.findById(requestId)
                .orElseThrow(() -> new RuntimeException("Request not found"));

        if (!request.getSender().getId().equals(currentUser.getId())) {
            throw new RuntimeException("You cannot cancel this request");
        }

        if (request.getStatus() != RequestStatus.PENDING) {
            throw new RuntimeException("Only pending requests can be cancelled");
        }

        request.setStatus(RequestStatus.CANCELLED);
        requestRepository.save(request);

        return "Request cancelled successfully";
    }

    public List<RequestResponse> getActiveExchanges() {

        User currentUser = getLoggedInUser();

        List<ExchangeRequest> sentRequests =
                requestRepository.findBySenderIdAndStatus(
                        currentUser.getId(),
                        RequestStatus.ACCEPTED
                );

        List<ExchangeRequest> receivedRequests =
                requestRepository.findByReceiverIdAndStatus(
                        currentUser.getId(),
                        RequestStatus.ACCEPTED
                );

        List<RequestResponse> exchanges = new ArrayList<>();

        // Exchanges where current user is the sender
        for (ExchangeRequest request : sentRequests) {

            User otherUser = request.getReceiver();

            exchanges.add(new RequestResponse(
                    request.getId(),
                    otherUser.getId(),
                    otherUser.getFullName(),
                    otherUser.getEmail(),
                    request.getStatus(),
                    request.getCreatedAt()
            ));
        }

        // Exchanges where current user is the receiver
        for (ExchangeRequest request : receivedRequests) {

            User otherUser = request.getSender();

            exchanges.add(new RequestResponse(
                    request.getId(),
                    otherUser.getId(),
                    otherUser.getFullName(),
                    otherUser.getEmail(),
                    request.getStatus(),
                    request.getCreatedAt()
            ));
        }

        return exchanges;
    }

    public String completeExchange(Long requestId) {

        User currentUser = getLoggedInUser();

        ExchangeRequest request = requestRepository.findById(requestId)
                .orElseThrow(() -> new RuntimeException("Request not found"));

        boolean isSender = request.getSender().getId()
                .equals(currentUser.getId());

        boolean isReceiver = request.getReceiver().getId()
                .equals(currentUser.getId());

        if (!isSender && !isReceiver) {
            throw new RuntimeException("You are not part of this exchange");
        }

        if (request.getStatus() != RequestStatus.ACCEPTED) {
            throw new RuntimeException("Only accepted exchanges can be completed");
        }

        request.setStatus(RequestStatus.COMPLETED);
        requestRepository.save(request);

        return "Exchange marked as completed";
    }

    public List<RequestResponse> getCompletedExchanges() {

        User currentUser = getLoggedInUser();

        List<ExchangeRequest> sentRequests =
                requestRepository.findBySenderIdAndStatus(
                        currentUser.getId(),
                        RequestStatus.COMPLETED
                );

        List<ExchangeRequest> receivedRequests =
                requestRepository.findByReceiverIdAndStatus(
                        currentUser.getId(),
                        RequestStatus.COMPLETED
                );

        List<RequestResponse> exchanges = new ArrayList<>();

        for (ExchangeRequest request : sentRequests) {

            User otherUser = request.getReceiver();

            exchanges.add(new RequestResponse(
                    request.getId(),
                    otherUser.getId(),
                    otherUser.getFullName(),
                    otherUser.getEmail(),
                    request.getStatus(),
                    request.getCreatedAt()
            ));
        }

        for (ExchangeRequest request : receivedRequests) {

            User otherUser = request.getSender();

            exchanges.add(new RequestResponse(
                    request.getId(),
                    otherUser.getId(),
                    otherUser.getFullName(),
                    otherUser.getEmail(),
                    request.getStatus(),
                    request.getCreatedAt()
            ));
        }

        return exchanges;
    }
}
