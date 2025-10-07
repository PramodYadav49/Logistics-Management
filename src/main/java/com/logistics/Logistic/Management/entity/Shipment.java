package com.logistics.Logistic.Management.entity;


import jakarta.persistence.*;
import java.time.LocalDate;

@Entity
@Table(name = "shipments")
public class Shipment {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String description;
    private double weight;
    private LocalDate shipmentDate;

    @ManyToOne
    @JoinColumn(name = "customer_id")
    private User customer;

    public Shipment() {}

    public Shipment(String description, double weight, LocalDate shipmentDate, User customer) {
        this.description = description;
        this.weight = weight;
        this.shipmentDate = shipmentDate;
        this.customer = customer;
    }

    // Getters and Setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }

    public double getWeight() { return weight; }
    public void setWeight(double weight) { this.weight = weight; }

    public LocalDate getShipmentDate() { return shipmentDate; }
    public void setShipmentDate(LocalDate shipmentDate) { this.shipmentDate = shipmentDate; }

    public User getCustomer() { return customer; }
    public void setCustomer(User customer) { this.customer = customer; }
}

