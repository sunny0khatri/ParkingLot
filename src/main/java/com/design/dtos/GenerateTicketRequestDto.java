package com.design.dtos;

import com.design.Models.VehicleType;
import com.design.strategy.ParkingSpotAssignmentStrategy.ParkingSpotAssignmentStrategyType;
import lombok.Getter;
import lombok.Setter;


@Getter @Setter
public class GenerateTicketRequestDto {
    private String VehicleNumber;
    private VehicleType vehicleType;
    private Long gateId;
    private String userName;
    private ParkingSpotAssignmentStrategyType parkingSpotAssignmentStrategyType;
}
