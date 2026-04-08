package com.design.dtos;

import com.design.Models.Ticket;
import lombok.Getter;
import lombok.Setter;


@Getter @Setter
public class GenerateTicketResponseDto {
    private Ticket ticket;
    private ResponseStatus responseStatus;
}
