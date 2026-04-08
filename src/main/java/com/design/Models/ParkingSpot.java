package com.design.Models;


import lombok.Getter;
import lombok.Setter;

@Getter @Setter
public class ParkingSpot extends BaseModel{
    private String spotNumber;
    private VehicleType vehicleType;
    private ParkingSpotStatus spotStatus;
}
