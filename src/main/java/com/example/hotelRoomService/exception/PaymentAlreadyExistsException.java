package com.example.hotelRoomService.exception;

import lombok.Data;
import lombok.EqualsAndHashCode;

import java.time.Instant;
@EqualsAndHashCode(callSuper = true)
@Data
public class PaymentAlreadyExistsException extends RuntimeException {
    private String errorCode = "PAYMENT_ALREADY_EXISTS";

    public PaymentAlreadyExistsException(){}
    public PaymentAlreadyExistsException(String msg) {
        super(msg);
    }
}
