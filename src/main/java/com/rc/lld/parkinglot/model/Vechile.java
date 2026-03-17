package com.rc.lld.parkinglot.model;

import com.scaler.parkinglot.model.enums.VechileType;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import lombok.Data;

@Data
@Entity
public class Vechile extends BaseModel{
    private String vechileNumber;
    @Enumerated(value = EnumType.ORDINAL)
    private VechileType vechileType;
}
