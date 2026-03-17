package com.scaler.parkinglot.model;

import jakarta.persistence.Entity;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.OneToMany;
import lombok.Data;

import java.util.List;

@Data
@Entity
public class ParkingLot extends BaseModel {
    private String address;
    @OneToMany
    @JoinColumn(name = "parking_lot_id")
    private List<Gate> gates;
    @OneToMany
    @JoinColumn(name = "parking_lot_id")
    private List<ParkingSpot> parkingSpots;
}
