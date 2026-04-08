package com.design.Models;


import lombok.Getter;
import lombok.Setter;

@Getter @Setter
public class Vehicle extends BaseModel{
    private String vehicleNumber;
    private String ownerName;
    private VehicleType vehicleType;

    public Vehicle(String vehicleNumber, String ownerName, VehicleType vehicleType){
        this.vehicleNumber=vehicleNumber;
        this.ownerName=ownerName;
        this.vehicleType=vehicleType;
    }
}
