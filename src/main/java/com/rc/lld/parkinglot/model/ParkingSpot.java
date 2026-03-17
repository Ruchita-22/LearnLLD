package com.rc.lld.parkinglot.model;

import com.scaler.parkinglot.model.enums.ParkingSpotStatus;
import com.scaler.parkinglot.model.enums.VechileType;
import jakarta.persistence.Entity;
import lombok.Data;

@Data
@Entity
public class ParkingSpot extends BaseModel{
    private String spotNumber;
    private VechileType vechileType;
    private ParkingSpotStatus parkingSpotStatus;
}
