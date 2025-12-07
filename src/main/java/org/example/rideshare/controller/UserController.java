package org.example.rideshare.controller;

import org.example.rideshare.model.Ride;
import org.example.rideshare.service.RideService;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/user/rides")
public class UserController {
    private final RideService rideService;
    public UserController(RideService rideService) { this.rideService = rideService; }

    @GetMapping
    public ResponseEntity<List<Ride>> myRides(Authentication auth) {
        String userId = auth.getName();
        return ResponseEntity.ok(rideService.getRidesForUser(userId));
    }
}
