package com.scaler.bookmyshow.dto.authDto;

import lombok.Data;

import java.util.List;

@Data
public class SetUserRolesRequestDto {
    private List<Long> roleIds;
}
