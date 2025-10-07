package com.logistics.Logistic.Management.service;

import com.logistics.Logistic.Management.entity.Shipment;
import com.logistics.Logistic.Management.repository.ShipmentRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class ShipmentService {

    @Autowired
    private ShipmentRepository shipmentRepository;

    public Shipment addShipment(Shipment shipment) {
        return shipmentRepository.save(shipment);
    }

    public List<Shipment> getAllShipments() {
        return shipmentRepository.findAll();
    }

    public Optional<Shipment> getShipmentById(Long id) {
        return shipmentRepository.findById(id);
    }

    public Shipment updateShipment(Long id, Shipment updatedShipment) {
        return shipmentRepository.findById(id).map(shipment -> {
            shipment.setDescription(updatedShipment.getDescription());
            shipment.setWeight(updatedShipment.getWeight());
            shipment.setShipmentDate(updatedShipment.getShipmentDate());
            shipment.setCustomer(updatedShipment.getCustomer());
            return shipmentRepository.save(shipment);
        }).orElse(null);
    }

    public void deleteShipment(Long id) {
        shipmentRepository.deleteById(id);
    }
}
