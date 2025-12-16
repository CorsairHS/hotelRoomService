package com.example.hotelRoomService.dto.response;

import com.example.hotelRoomService.model.enums.ReservationStatus;
import org.antlr.v4.runtime.misc.NotNull;

import java.time.LocalDate;

public record ReservationSummary(
        @NotNull Long reservationId,
        @NotNull LocalDate checkIn,
        @NotNull LocalDate checkOut,
        @NotNull double totalPrice,
        @NotNull ReservationStatus status
) {}
