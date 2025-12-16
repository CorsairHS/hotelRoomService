package com.example.hotelRoomService.exception;

import lombok.Data;
import lombok.EqualsAndHashCode;

import java.time.Instant;

@EqualsAndHashCode(callSuper = true)
@Data
public class ReservationAlreadyCancelledException extends RuntimeException {
    private String errorCode = "RESERVATION_ALREADY_CANCELLED";

    public ReservationAlreadyCancelledException(){}
    public ReservationAlreadyCancelledException(String msg) {
        super(msg);
    }
}
