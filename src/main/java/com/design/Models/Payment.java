package com.design.Models;

import lombok.Getter;
import lombok.Setter;

import java.time.LocalDateTime;


@Getter @Setter
public class Payment extends BaseModel{
    private double amount;
    private LocalDateTime time;
    private String referenceNumber;
    private PaymentStatus status;
}
