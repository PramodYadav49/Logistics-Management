package com.logistics.Logistic.Management.service;

import com.logistics.Logistic.Management.entity.Location;
import com.logistics.Logistic.Management.repository.LocationRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class LocationService {

    @Autowired
    private LocationRepository locationRepository;

    public Location addLocation(Location location) {
        return locationRepository.save(location);
    }

    public List<Location> getAllLocations() {
        return locationRepository.findAll();
    }

    public Optional<Location> getLocationById(Long id) {
        return locationRepository.findById(id);
    }

    public Location updateLocation(Long id, Location updatedLocation) {
        return locationRepository.findById(id).map(location -> {
            location.setAddress(updatedLocation.getAddress());
            location.setCity(updatedLocation.getCity());
            location.setState(updatedLocation.getState());
            location.setPostalCode(updatedLocation.getPostalCode());
            return locationRepository.save(location);
        }).orElse(null);
    }

    public void deleteLocation(Long id) {
        locationRepository.deleteById(id);
    }
}
