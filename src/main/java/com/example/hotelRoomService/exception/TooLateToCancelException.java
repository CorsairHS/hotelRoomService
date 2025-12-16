package com.example.hotelRoomService.exception;

import lombok.Data;
import lombok.EqualsAndHashCode;

import java.time.Instant;
@EqualsAndHashCode(callSuper = true)
@Data
public class TooLateToCancelException extends RuntimeException {
    private String errorCode = "TOO_LATE_TO_CANCEL";
    public TooLateToCancelException(){}
    public TooLateToCancelException(String msg) {
        super(msg);
    }
}
