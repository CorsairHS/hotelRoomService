package com.example.hotelRoomService.dto.request;

import org.antlr.v4.runtime.misc.NotNull;

import java.time.LocalDate;

public record UpdateReservationRequest(
        @NotNull Long reservationId,
        @NotNull LocalDate checkIn,
        @NotNull LocalDate checkOut) {
}
