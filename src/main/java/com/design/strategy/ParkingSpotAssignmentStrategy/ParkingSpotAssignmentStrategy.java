package com.design.strategy.ParkingSpotAssignmentStrategy;

import com.design.Models.ParkingSpot;
import com.design.Models.Vehicle;

public interface ParkingSpotAssignmentStrategy {
    public ParkingSpot assignParkingSpot(Vehicle vehicle);
}
