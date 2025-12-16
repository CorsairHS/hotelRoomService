package com.example.hotelRoomService.dto.request;

import org.antlr.v4.runtime.misc.NotNull;

import java.time.LocalDate;

public record CreateReservationRequest(
        @NotNull Long guestId,
        @NotNull Long roomId,
        @NotNull LocalDate checkIn,
        @NotNull LocalDate checkOut
) {}
