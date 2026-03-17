package com.scaler.bookmyshow.dto.authDto;

import lombok.Data;

@Data
public class ValidateTokenRequestDto {
    private Long userId;
    private String token;
}
