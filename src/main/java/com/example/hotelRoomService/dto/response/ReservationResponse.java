package com.example.hotelRoomService.dto.response;

import com.example.hotelRoomService.model.enums.ReservationStatus;

import java.time.LocalDate;

public record ReservationResponse(
        Long reservationId,
        String guestName,
        int roomNumber,
        LocalDate checkIn,
        LocalDate checkOut,
        double totalPrice,
        ReservationStatus status
) {}


