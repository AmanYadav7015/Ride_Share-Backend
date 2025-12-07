package org.example.rideshare.controller;

import org.example.rideshare.dto.CreateRideRequest;
import org.example.rideshare.model.Ride;
import org.example.rideshare.service.RideService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/rides")
public class RideController {
    private final RideService rideService;

    public RideController(RideService rideService) { this.rideService = rideService; }

    @PostMapping
    public ResponseEntity<Ride> createRide(@Valid @RequestBody CreateRideRequest req, Authentication auth) {
        String userId = auth.getName();
        Ride r = rideService.createRide(req, userId);
        return ResponseEntity.ok(r);
    }

    @PostMapping("/{rideId}/complete")
    public ResponseEntity<Ride> completeRide(@PathVariable String rideId) {
        Ride r = rideService.completeRide(rideId);
        return ResponseEntity.ok(r);
    }
}
