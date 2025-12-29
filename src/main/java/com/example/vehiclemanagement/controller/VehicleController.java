package com.example.vehiclemanagement.controller;

import com.example.vehiclemanagement.entity.Vehicle;
import com.example.vehiclemanagement.service.VehicleService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/vehicles")
public class VehicleController {

    private final VehicleService service;

    public VehicleController(VehicleService service) {
        this.service = service;
    }

    // POST /vehicles
    @PostMapping
    public Vehicle addVehicle(@RequestBody Vehicle vehicle) {
        return service.saveVehicle(vehicle);
    }

    // GET /vehicles
    @GetMapping
    public List<Vehicle> getVehicles() {
        return service.getAllVehicles();
    }

    // PUT /vehicles/{id}
    @PutMapping("/{id}")
    public Vehicle updateVehicle(@PathVariable Long id,
                                 @RequestBody Vehicle vehicle) {
        return service.updateVehicle(id, vehicle);
    }

    // DELETE /vehicles/{id}
    @DeleteMapping("/{id}")
    public String deleteVehicle(@PathVariable Long id) {
        service.deleteVehicle(id);
        return "Vehicle deleted successfully";
    }
}

