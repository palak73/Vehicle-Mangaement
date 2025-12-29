package com.example.vehiclemanagement.service;

import com.example.vehiclemanagement.entity.Vehicle;
import com.example.vehiclemanagement.repository.VehicleRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class VehicleService {

    private final VehicleRepository repository;

    public VehicleService(VehicleRepository repository) {
        this.repository = repository;
    }

    public Vehicle saveVehicle(Vehicle vehicle) {
        return repository.save(vehicle);
    }

    public List<Vehicle> getAllVehicles() {
        return repository.findAll();
    }

    public Vehicle updateVehicle(Long id, Vehicle vehicle) {
        Vehicle existing = repository.findById(id).orElseThrow();
        existing.setVehicleNumber(vehicle.getVehicleNumber());
        existing.setOwnerName(vehicle.getOwnerName());
        return repository.save(existing);
    }

    public void deleteVehicle(Long id) {
        repository.deleteById(id);
    }
}
