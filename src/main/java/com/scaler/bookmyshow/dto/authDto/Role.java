package com.scaler.bookmyshow.dto.authDto;

import lombok.Data;

@Data
public class Role {
    private String role;

    public Role setRole(String role) {
        this.role = role;
        return this;
    }
}
