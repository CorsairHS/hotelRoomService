package com.example.hotelRoomService.dto.response;

import java.util.List;

public record GuestReservationResponse(
        Long guestId,
        String guestName,
        List<ReservationSummary> reservations
) {}
