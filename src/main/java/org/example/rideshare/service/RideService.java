package org.example.rideshare.service;

import org.example.rideshare.dto.CreateRideRequest;
import org.example.rideshare.exception.NotFoundException;
import org.example.rideshare.model.Ride;
import org.example.rideshare.repository.RideRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class RideService {
    private final RideRepository rideRepository;

    public RideService(RideRepository rideRepository) {
        this.rideRepository = rideRepository;
    }

    public Ride createRide(CreateRideRequest req, String userId) {
        Ride r = new Ride();
        r.setPickupLocation(req.getPickupLocation());
        r.setDropLocation(req.getDropLocation());
        r.setStatus("REQUESTED");
        r.setUserId(userId);
        return rideRepository.save(r);
    }

    public List<Ride> getPendingRides() {
        return rideRepository.findByStatus("REQUESTED");
    }

    public Ride acceptRide(String rideId, String driverId) {
        Ride r = rideRepository.findById(rideId).orElseThrow(() -> new NotFoundException("Ride not found"));
        if (!"REQUESTED".equals(r.getStatus())) {
            throw new IllegalArgumentException("Ride is not in REQUESTED state");
        }
        r.setDriverId(driverId);
        r.setStatus("ACCEPTED");
        return rideRepository.save(r);
    }

    public Ride completeRide(String rideId) {
        Ride r = rideRepository.findById(rideId).orElseThrow(() -> new NotFoundException("Ride not found"));
        if (!"ACCEPTED".equals(r.getStatus())) {
            throw new IllegalArgumentException("Ride must be ACCEPTED to complete");
        }
        r.setStatus("COMPLETED");
        return rideRepository.save(r);
    }

    public List<Ride> getRidesForUser(String userId) {
        return rideRepository.findByUserId(userId);
    }
}
