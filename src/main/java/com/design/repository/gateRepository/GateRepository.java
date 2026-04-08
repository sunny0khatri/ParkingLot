package com.design.repository.gateRepository;

import com.design.Models.Gate;

import java.util.HashMap;
import java.util.Optional;

public class GateRepository {
    HashMap<Long, Gate> gateMap=new HashMap<>();
    Long gateId=0L;

    public Gate save(Gate gate){
        if(gate.getId()==null){
            //insert operation
            gateId++;
            gate.setId(gateId);
            gateMap.put(gateId,gate);
        }else{
            //update operation
            gateMap.put(gate.getId(),gate);
        }
        return gate;
    }

    public Optional<Gate> findById(Long gateId){
        if(gateMap.containsKey(gateId))
            return Optional.of(gateMap.get(gateId));
        return Optional.empty();
    }
}
