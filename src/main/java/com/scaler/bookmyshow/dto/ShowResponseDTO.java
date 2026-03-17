package com.scaler.bookmyshow.dto;

import lombok.Data;

import java.util.Date;

@Data
public class ShowResponseDTO {
    private Long showId;
    private Date startTime;
    private Date endTime;

}
