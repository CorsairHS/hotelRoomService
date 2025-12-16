package com.example.hotelRoomService.dto.response;

import com.example.hotelRoomService.model.enums.PaymentStatus;

public record PaymentResponse(
        Long paymentId,
        Long reservationId,
        double amount,
        PaymentStatus paymentStatus,
        String message
) {
}
