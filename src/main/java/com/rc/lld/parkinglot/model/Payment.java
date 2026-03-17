package com.rc.lld.parkinglot.model;

import com.scaler.parkinglot.model.enums.PaymentMode;
import lombok.Data;

import java.util.Date;

public class Payment {
    private double amount;
    private PaymentMode paymentMode;
    private String referenceId;
    private Date paymentTime;
}
