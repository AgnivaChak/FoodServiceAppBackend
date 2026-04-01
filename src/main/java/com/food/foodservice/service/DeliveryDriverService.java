package com.food.foodservice.service;

import java.util.List;
import java.util.stream.Collectors;

import org.springframework.stereotype.Service;

import com.food.foodservice.entity.DeliveryDriver;
import com.food.foodservice.exception.ResourceNotFoundException;
import com.food.foodservice.repository.DeliveryDriverRepository;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class DeliveryDriverService {

    
    private final DeliveryDriverRepository repository;

    public List<DeliveryDriver> getAllDrivers() {
        return repository.findAll();
    }

    public DeliveryDriver getDriverById(int id) {
        return repository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("DeliveryDriver", "id", id));
    }

    public List<DeliveryDriver> getDriversByName(String driverName) {
        return repository.findByDriverName(driverName);
    }

    public List<DeliveryDriver> getDriversByPhone(String driverPhone) {
        List<DeliveryDriver> drivers = repository.findByDriverPhone(driverPhone);
        if (drivers == null || drivers.isEmpty()) {
            drivers = repository.findByDriverPhoneContaining(driverPhone);
        }

        if (drivers == null || drivers.isEmpty()) {
            String norm = driverPhone == null ? "" : driverPhone.replaceAll("\\D", "");
            if (!norm.isEmpty()) {
                List<DeliveryDriver> all = repository.findAll();
                drivers = all.stream()
                        .filter(d -> {
                            String p = d.getDriverPhone();
                            if (p == null) return false;
                            String pn = p.replaceAll("\\D", "");
                            return pn.contains(norm);
                        })
                        .collect(Collectors.toList());
            }
        }

        return drivers == null ? List.of() : drivers;
    }

    public List<DeliveryDriver> getDriversByVehicle(String driverVehicle) {
        return repository.findByDriverVehicle(driverVehicle);
    }

    public DeliveryDriver addDriver(DeliveryDriver driver) {
        return repository.save(driver);
    }

    public DeliveryDriver updateDriver(int id, DeliveryDriver updatedDriver) {
        return repository.findById(id).map(driver -> {
            driver.setDriverName(updatedDriver.getDriverName());
            driver.setDriverPhone(updatedDriver.getDriverPhone());
            driver.setDriverVehicle(updatedDriver.getDriverVehicle());
            return repository.save(driver);
        }).orElseThrow(() -> new ResourceNotFoundException("DeliveryDriver", "id", id));
    }

    // public void deleteDriver(int id) {
    //     repository.deleteById(id);
    // }

    public DeliveryDriver updateLocation(int id, Double lat, Double lon) {
   
        throw new UnsupportedOperationException("Unimplemented method 'updateLocation'");
    }

    public DeliveryDriver updateAssignedOrders(int id, List<Integer> orderIds) {
      
        throw new UnsupportedOperationException("Unimplemented method 'updateAssignedOrders'");
    }
}