package com.logistics.Logistic.Management.controller;

import com.logistics.Logistic.Management.dto.DeliveryRequest;
import com.logistics.Logistic.Management.entity.Delivery;
import com.logistics.Logistic.Management.entity.Shipment;
import com.logistics.Logistic.Management.entity.User;
import com.logistics.Logistic.Management.entity.Vehicle;
import com.logistics.Logistic.Management.entity.Location;
import com.logistics.Logistic.Management.repository.DeliveryRepository;
import com.logistics.Logistic.Management.repository.ShipmentRepository;
import com.logistics.Logistic.Management.repository.UserRepository;
import com.logistics.Logistic.Management.repository.VehicleRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/deliveries")
public class DeliveryController {

    @Autowired
    private DeliveryRepository deliveryRepository;

    @Autowired
    private ShipmentRepository shipmentRepository;

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private VehicleRepository vehicleRepository;

    // Create a new Delivery
    @PostMapping
    public Delivery createDelivery(@RequestBody DeliveryRequest request) {

        Delivery delivery = new Delivery();

        // Fetch shipment
        Shipment shipment = shipmentRepository.findById(request.getShipmentId())
                .orElseThrow(() -> new RuntimeException("Shipment not found"));
        delivery.setShipment(shipment);

        // Assign vehicle from shipment



        // Fetch driver
        User driver = userRepository.findById(request.getDriverId())
                .orElseThrow(() -> new RuntimeException("Driver not found"));
        delivery.setDriver(driver);



        // Set status
        delivery.setStatus(request.getDeliveryStatus());

        // Optionally, set deliveryTime to null initially
        delivery.setDeliveryTime(null);

        return deliveryRepository.save(delivery);
    }

    // Get all deliveries
    @GetMapping
    public List<Delivery> getAllDeliveries() {
        return deliveryRepository.findAll();
    }

    // Get delivery by ID
    @GetMapping("/{id}")
    public Delivery getDeliveryById(@PathVariable Long id) {
        return deliveryRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Delivery not found"));
    }

    // Update delivery status
    @PutMapping("/{id}")
    public Delivery updateDeliveryStatus(@PathVariable Long id, @RequestParam String status) {
        Delivery delivery = deliveryRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Delivery not found"));
        delivery.setStatus(status);
        return deliveryRepository.save(delivery);
    }

    // Delete delivery
    @DeleteMapping("/{id}")
    public String deleteDelivery(@PathVariable Long id) {
        deliveryRepository.deleteById(id);
        return "Delivery deleted successfully with ID: " + id;
    }
}
