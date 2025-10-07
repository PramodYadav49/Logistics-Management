package com.logistics.Logistic.Management.service;

import com.logistics.Logistic.Management.entity.Delivery;
import com.logistics.Logistic.Management.repository.DeliveryRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class DeliveryService {

    @Autowired
    private DeliveryRepository deliveryRepository;

    public Delivery addDelivery(Delivery delivery) {
        return deliveryRepository.save(delivery);
    }

    public List<Delivery> getAllDeliveries() {
        return deliveryRepository.findAll();
    }

    public Optional<Delivery> getDeliveryById(Long id) {
        return deliveryRepository.findById(id);
    }

    public Delivery updateDelivery(Long id, Delivery updatedDelivery) {
        return deliveryRepository.findById(id).map(delivery -> {
            delivery.setShipment(updatedDelivery.getShipment());
            delivery.setVehicle(updatedDelivery.getVehicle());
            delivery.setDriver(updatedDelivery.getDriver());
            delivery.setPickupLocation(updatedDelivery.getPickupLocation());
            delivery.setDeliveryLocation(updatedDelivery.getDeliveryLocation());
            delivery.setStatus(updatedDelivery.getStatus());
            delivery.setDeliveryTime(updatedDelivery.getDeliveryTime());
            return deliveryRepository.save(delivery);
        }).orElse(null);
    }

    public void deleteDelivery(Long id) {
        deliveryRepository.deleteById(id);
    }
}
