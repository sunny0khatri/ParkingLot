package com.design.Models;

import lombok.Getter;
import lombok.Setter;

import java.time.LocalDateTime;
import java.util.Date;


@Getter @Setter
public class Ticket extends BaseModel{
    private String number;
    private Vehicle vehicle;
    private ParkingSpot parkingSpot;
    private Date entryTime;
    private Gate gate;
}
