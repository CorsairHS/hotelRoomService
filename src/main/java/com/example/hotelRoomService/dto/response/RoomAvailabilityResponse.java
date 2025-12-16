package com.example.hotelRoomService.dto.response;

public record RoomAvailabilityResponse(
        int roomNumber,
        boolean available,
        String message
) {}
