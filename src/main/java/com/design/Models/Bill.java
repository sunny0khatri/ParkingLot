package com.design.Models;

import lombok.Getter;
import lombok.Setter;

import java.time.LocalDateTime;
import java.util.List;


@Getter @Setter
public class Bill extends BaseModel{
    private String number;
    private Ticket ticket;
    private double amount;
    private LocalDateTime exitTime;
    private List<Payment> payments;
    private Gate gate;
    private Operator operator;
}
