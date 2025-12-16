package com.example.hotelRoomService.dto.request;

import com.example.hotelRoomService.model.enums.PaymentMethod;

public record PaymentRequest(
        Long reservationId,
        PaymentMethod paymentMethod
) {
}
