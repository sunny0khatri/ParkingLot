package com.design.repository.vehicleRepository;

import com.design.Models.Vehicle;

import java.util.HashMap;
import java.util.Optional;

public class VehicleRepository {
    HashMap<Long, Vehicle> vehicleMap=new HashMap<>();
    private Long vehicleId=0L;

    public Vehicle save(Vehicle vehicle){
        if (vehicle.getId()==null){
            vehicleId++;
            vehicle.setId(vehicleId);
            vehicleMap.put(vehicleId,vehicle);
        }else{
            vehicleMap.put(vehicle.getId(),vehicle);
        }
        return vehicle;
    }


    public Optional<Vehicle> findById(Long vehicleId){
        if (vehicleMap.containsKey(vehicleId))
            return Optional.of(vehicleMap.get(vehicleId));
        return Optional.empty();
    }

    public Optional<Vehicle> findByNumber(String vehicleNumber){
        for(Vehicle vehicle:vehicleMap.values()){
            if (vehicle.getVehicleNumber().equals(vehicleNumber))
                return Optional.of(vehicle);
        }
        return Optional.empty();
    }
}
