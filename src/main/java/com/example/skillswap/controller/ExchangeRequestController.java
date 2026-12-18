
package com.example.skillswap.controller;

import com.example.skillswap.dto.RequestResponse;
import com.example.skillswap.dto.SendRequest;
import com.example.skillswap.service.ExchangeRequestService;

import jakarta.validation.Valid;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/requests")
public class ExchangeRequestController {

    private final ExchangeRequestService requestService;

    public ExchangeRequestController(
            ExchangeRequestService requestService) {
        this.requestService = requestService;
    }

    @PostMapping
    public ResponseEntity<String> sendRequest(
            @Valid @RequestBody SendRequest request) {

        String response = requestService.sendRequest(request);

        return ResponseEntity.ok(response);
    }

    @GetMapping("/sent")
    public ResponseEntity<List<RequestResponse>> getSentRequests() {
        return ResponseEntity.ok(requestService.getSentRequests());
    }

    @GetMapping("/received")
    public ResponseEntity<List<RequestResponse>> getReceivedRequests() {
        return ResponseEntity.ok(requestService.getReceivedRequests());
    }


    @PutMapping("/{requestId}/accept")
    public ResponseEntity<String> acceptRequest(
            @PathVariable Long requestId) {

        return ResponseEntity.ok(
                requestService.acceptRequest(requestId)
        );
    }

    @PutMapping("/{requestId}/reject")
    public ResponseEntity<String> rejectRequest(
            @PathVariable Long requestId) {

        return ResponseEntity.ok(
                requestService.rejectRequest(requestId)
        );
    }

    @PutMapping("/{requestId}/cancel")
    public ResponseEntity<String> cancelRequest(
            @PathVariable Long requestId) {

        return ResponseEntity.ok(
                requestService.cancelRequest(requestId)
        );
    }

    @GetMapping("/active")
    public ResponseEntity<List<RequestResponse>> getActiveExchanges() {
        return ResponseEntity.ok(requestService.getActiveExchanges());
    }

    @PutMapping("/{requestId}/complete")
    public ResponseEntity<String> completeExchange(
            @PathVariable Long requestId) {

        return ResponseEntity.ok(
                requestService.completeExchange(requestId)
        );
    }

    @GetMapping("/completed")
    public ResponseEntity<List<RequestResponse>> getCompletedExchanges() {
        return ResponseEntity.ok(
                requestService.getCompletedExchanges()
        );
    }

}
