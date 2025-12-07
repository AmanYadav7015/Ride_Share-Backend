package org.example.rideshare.controller;

import org.example.rideshare.model.Ride;
import org.example.rideshare.service.RideService;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/driver/rides")
public class DriverController {
    private final RideService rideService;
    public DriverController(RideService rideService) { this.rideService = rideService; }

    @GetMapping("/requests")
    @PreAuthorize("hasAuthority('ROLE_DRIVER')")
    public ResponseEntity<List<Ride>> pendingRequests() {
        return ResponseEntity.ok(rideService.getPendingRides());
    }

    @PostMapping("/{rideId}/accept")
    @PreAuthorize("hasAuthority('ROLE_DRIVER')")
    public ResponseEntity<Ride> accept(@PathVariable String rideId, Authentication auth) {
        String driverId = auth.getName();
        return ResponseEntity.ok(rideService.acceptRide(rideId, driverId));
    }
}
