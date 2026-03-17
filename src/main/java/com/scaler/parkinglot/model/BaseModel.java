package com.scaler.parkinglot.model;


import jakarta.persistence.*;
import lombok.Data;

@Data
@Entity
@MappedSuperclass
public class BaseModel {
    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private Long id;
}
