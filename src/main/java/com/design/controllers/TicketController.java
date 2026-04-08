package com.design.controllers;

import com.design.Models.Ticket;
import com.design.dtos.GenerateTicketRequestDto;
import com.design.dtos.GenerateTicketResponseDto;
import com.design.dtos.ResponseStatus;
import com.design.exception.GateNotFoundException;
import com.design.services.TicketService.TicketService;

public class TicketController {

    private TicketService ticketService;

    public TicketController(TicketService ticketService){
        this.ticketService=ticketService;
    }

    public GenerateTicketResponseDto generateTicket(GenerateTicketRequestDto generateTicketRequestDto) throws GateNotFoundException {
        Ticket ticket= ticketService.generateTicket(generateTicketRequestDto.getGateId(),generateTicketRequestDto.getVehicleNumber(),generateTicketRequestDto.getVehicleType(),
                generateTicketRequestDto.getUserName(),generateTicketRequestDto.getParkingSpotAssignmentStrategyType());

        GenerateTicketResponseDto responseDto=new GenerateTicketResponseDto();
        responseDto.setTicket(ticket);
        if(ticket!=null)
            responseDto.setResponseStatus(ResponseStatus.SUCCESS);
        else
            responseDto.setResponseStatus(ResponseStatus.FAILURE);
        return responseDto;

    }
}
