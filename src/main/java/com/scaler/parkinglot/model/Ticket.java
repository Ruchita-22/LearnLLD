package com.scaler.parkinglot.model;
import jakarta.persistence.Entity;

import lombok.Data;

import java.util.Date;

@Data
@Entity
public class Ticket extends BaseModel {

    private Vechile vechile;
    private Date entryTime;
    private Date exitTime;

}
