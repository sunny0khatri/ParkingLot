package com.design.factory;

import com.design.strategy.ParkingSpotAssignmentStrategy.NearestParkingSpotAssignmentStrategy;
import com.design.strategy.ParkingSpotAssignmentStrategy.ParkingSpotAssignmentStrategy;
import com.design.strategy.ParkingSpotAssignmentStrategy.ParkingSpotAssignmentStrategyType;
import com.design.strategy.ParkingSpotAssignmentStrategy.RandomParkingSpotAssignmentStrategy;

public class ParkingSpotAssignmentStrategyFactory {
    public static ParkingSpotAssignmentStrategy getParkingSpotAssignmentStrategy(
            ParkingSpotAssignmentStrategyType parkingSpotAssignmentStrategyType){
        if (parkingSpotAssignmentStrategyType.equals(ParkingSpotAssignmentStrategyType.RANDOM)){
            return new RandomParkingSpotAssignmentStrategy();
        }
        if(parkingSpotAssignmentStrategyType.equals(ParkingSpotAssignmentStrategyType.NEAREST)){
            return new NearestParkingSpotAssignmentStrategy();
        }
        return null;
    }
}
