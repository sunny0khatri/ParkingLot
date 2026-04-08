package com.design.services.TicketService;

import com.design.Models.*;
import com.design.exception.GateNotFoundException;
import com.design.factory.ParkingSpotAssignmentStrategyFactory;
import com.design.repository.gateRepository.GateRepository;
import com.design.repository.ticketRepository.TicketRepository;
import com.design.repository.vehicleRepository.VehicleRepository;
import com.design.strategy.ParkingSpotAssignmentStrategy.ParkingSpotAssignmentStrategy;
import com.design.strategy.ParkingSpotAssignmentStrategy.ParkingSpotAssignmentStrategyType;

import java.util.Date;
import java.util.Optional;
import java.util.Random;
import java.util.UUID;

public class TicketService {
    private GateRepository gateRepository;
    private VehicleRepository vehicleRepository;
    private TicketRepository ticketRepository;


    public TicketService(GateRepository gateRepository, VehicleRepository vehicleRepository, TicketRepository ticketRepository){
        this.gateRepository=gateRepository;
        this.vehicleRepository=vehicleRepository;
        this.ticketRepository=ticketRepository;
    }

    public Ticket generateTicket(Long gateId, String vehicleNumber, VehicleType vehicleType,
                                 String userName, ParkingSpotAssignmentStrategyType parkingSpotAssignmentStrategyType) throws GateNotFoundException {

        /*
        1. get details of gate from DB using gateId
        2. if gateId is invalid, throw an exception.
        3. check if the vehicle is present in the db. if not store the vehicle detail.
        4. assign the parking spot.
        5. generate the ticket.
         */

        Optional<Gate> optionalGate=gateRepository.findById(gateId);
        if(optionalGate.isEmpty()){
            throw new GateNotFoundException("gate with " + gateId + " not found");
        }
        Gate gate=optionalGate.get();
        Vehicle vehicle=null;
        Optional<Vehicle> optionalVehicle=vehicleRepository.findByNumber(vehicleNumber);
        if (optionalVehicle.isEmpty()){
            vehicle=new Vehicle(vehicleNumber,userName,vehicleType);
            vehicle=vehicleRepository.save(vehicle);
        }else{
            vehicle=optionalVehicle.get();
        }

        ParkingSpotAssignmentStrategy spotAssignmentStrategy= ParkingSpotAssignmentStrategyFactory.getParkingSpotAssignmentStrategy(parkingSpotAssignmentStrategyType);

        ParkingSpot parkingSpot=null;
        if(spotAssignmentStrategy!=null)
            parkingSpot=spotAssignmentStrategy.assignParkingSpot(vehicle);


        Ticket ticket=new Ticket();
        ticket.setEntryTime(new Date());
        ticket.setGate(gate);
        ticket.setVehicle(vehicle);
        ticket.setParkingSpot(parkingSpot);
        ticket.setNumber(String.valueOf(UUID.randomUUID()));


        //save and return ticket
        return ticketRepository.save(ticket);
    }
}
