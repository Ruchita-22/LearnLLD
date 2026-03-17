package com.rc.lld.parkinglot.model;

import com.scaler.parkinglot.model.enums.BillStatus;
import jakarta.persistence.Entity;
import lombok.Data;

import java.util.List;

@Data
@Entity
public class Bill extends BaseModel{
    private Ticket ticket;
    private double amount;
    private Gate gate;
    private List<Payment> payments;
    private BillStatus billStatus;

}
