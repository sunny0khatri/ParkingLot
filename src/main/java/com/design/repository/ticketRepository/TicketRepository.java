package com.design.repository.ticketRepository;

import com.design.Models.Ticket;

import java.util.HashMap;
import java.util.Map;

public class TicketRepository {
    private HashMap<Long, Ticket> ticketMap=new HashMap<>();
    private Long ticketId=0L;


    public Ticket save(Ticket ticket){
        if (ticket.getId()==null){
            ticketId++;
            ticket.setId(ticketId);
            ticketMap.put(ticketId,ticket);
        }else{
            ticketMap.put(ticketId,ticket);
        }
        return ticket;
    }
}
