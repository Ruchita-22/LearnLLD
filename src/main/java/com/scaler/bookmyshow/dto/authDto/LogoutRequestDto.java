package com.scaler.bookmyshow.dto.authDto;

import lombok.Data;

@Data
public class LogoutRequestDto {
    private String token;
    private Long userId;
}
