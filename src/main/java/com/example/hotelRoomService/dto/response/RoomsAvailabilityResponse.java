package com.example.hotelRoomService.dto.response;

import com.example.hotelRoomService.model.enums.RoomType;

public record RoomsAvailabilityResponse(
        int roomNumber,
        RoomType roomType,
        int capacity,
        double pricePerNight
) {
}
