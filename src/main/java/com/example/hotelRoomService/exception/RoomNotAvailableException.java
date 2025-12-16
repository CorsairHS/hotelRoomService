package com.example.hotelRoomService.exception;


import lombok.Data;
import lombok.EqualsAndHashCode;

@EqualsAndHashCode(callSuper = true)
@Data
public class RoomNotAvailableException extends RuntimeException {
    private String errorCode = "ROOM_NOT_AVAILABLE";

    public RoomNotAvailableException(){}
    public RoomNotAvailableException(String msg) {
        super(msg);
    }

}
