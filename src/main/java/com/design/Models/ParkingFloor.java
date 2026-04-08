package com.design.Models;

import lombok.Getter;
import lombok.Setter;

import java.util.List;


@Getter @Setter
public class ParkingFloor extends BaseModel{
    private int floorNumber;
    List<ParkingSpot> parkingSpots;
}
