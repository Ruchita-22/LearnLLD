package com.scaler.bookmyshow.dto.authDto;

import lombok.Data;

@Data
public class LoginRequestDto {
    private String email;
    private String password;
}
