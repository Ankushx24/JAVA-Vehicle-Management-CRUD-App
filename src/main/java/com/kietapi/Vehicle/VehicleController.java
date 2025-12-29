package com.kietapi.Vehicle;

import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;

@RestController
@RequestMapping("/vehicles")
public class VehicleController {

    private List<Vehicle> vehicleList = new ArrayList<>();

    @PostMapping
    public String addVehicle(@RequestBody Vehicle vehicle) {
        vehicleList.add(vehicle);
        return "Vehicle added successfully";
    }

    @GetMapping
    public List<Vehicle> getAllVehicles() {
        return vehicleList;
    }

    @PutMapping("/{id}")
    public String updateVehicle(@PathVariable int id,
                                @RequestBody Vehicle updatedVehicle) {

        for (Vehicle v : vehicleList) {
            if (v.getId() == id) {
                v.setVehicleNumber(updatedVehicle.getVehicleNumber());
                v.setOwnerName(updatedVehicle.getOwnerName());
                return "Vehicle updated successfully";
            }
        }
        return "Vehicle not found";
    }

    @DeleteMapping("/{id}")
    public String deleteVehicle(@PathVariable int id) {
        vehicleList.removeIf(v -> v.getId() == id);
        return "Vehicle deleted successfully";
    }
}
