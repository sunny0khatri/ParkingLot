package com.design;

import com.design.Models.Ticket;
import com.design.Models.VehicleType;
import com.design.controllers.TicketController;
import com.design.dtos.GenerateTicketRequestDto;
import com.design.exception.GateNotFoundException;
import com.design.repository.gateRepository.GateRepository;
import com.design.repository.ticketRepository.TicketRepository;
import com.design.repository.vehicleRepository.VehicleRepository;
import com.design.services.TicketService.TicketService;
import com.design.strategy.ParkingSpotAssignmentStrategy.ParkingSpotAssignmentStrategyType;

public class Main {
    public static void main(String[] args) {


        GenerateTicketRequestDto ticketRequestDto=new GenerateTicketRequestDto();
        ticketRequestDto.setGateId(123L);
        ticketRequestDto.setUserName("abcd");
        ticketRequestDto.setVehicleNumber("BR01XY1234");
        ticketRequestDto.setVehicleType(VehicleType.SEDAN);
        ticketRequestDto.setParkingSpotAssignmentStrategyType(ParkingSpotAssignmentStrategyType.NEAREST);


        GateRepository gateRepository=new GateRepository();
        TicketRepository ticketRepository=new TicketRepository();
        VehicleRepository vehicleRepository=new VehicleRepository();
        TicketService ticketService=new TicketService(gateRepository,vehicleRepository,ticketRepository);

        TicketController ticketController=new TicketController(ticketService);
        try {
            Ticket ticket= ticketController.generateTicket(ticketRequestDto).getTicket();
        } catch (GateNotFoundException e) {
            e.printStackTrace();
        }
    }
}
