package com.rc.lld.parkinglot.model;

import com.scaler.parkinglot.model.enums.GateType;
import jakarta.persistence.Entity;
import lombok.Data;

@Data
@Entity
public class Gate extends BaseModel{
    private GateType gateType;
}
