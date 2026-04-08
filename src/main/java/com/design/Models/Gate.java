package com.design.Models;


import lombok.Getter;
import lombok.Setter;

@Getter @Setter
public class Gate extends BaseModel{
    private String gateNumber;
    private Operator operator;
    private GateType gateType;
}
