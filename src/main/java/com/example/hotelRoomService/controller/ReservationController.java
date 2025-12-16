package com.example.hotelRoomService.controller;

import com.example.hotelRoomService.dto.request.CreateReservationRequest;
import com.example.hotelRoomService.dto.request.UpdateReservationRequest;
import com.example.hotelRoomService.dto.response.ReservationSummary;
import com.example.hotelRoomService.dto.response.GuestReservationResponse;
import com.example.hotelRoomService.dto.response.ReservationResponse;
import com.example.hotelRoomService.model.entities.Guest;
import com.example.hotelRoomService.model.entities.Reservation;
import com.example.hotelRoomService.service.GuestService;
import com.example.hotelRoomService.service.ReservationService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/reservations")
@RequiredArgsConstructor
public class ReservationController {
    private final ReservationService reservationService;
    private final GuestService guestService;
    @PostMapping
    public ReservationResponse createReservation(@RequestBody @Valid CreateReservationRequest request) {
        return reservationService.createReservation(request.guestId(), request.roomId(), request.checkIn(), request.checkOut());
    }
    @DeleteMapping("/{id}")
    public void cancelReservation(@PathVariable Long id) {
        reservationService.cancelReservation(id);
    }
    @GetMapping("room/{id}")
    public List<ReservationResponse> getReservationsForRoom(@PathVariable Long id){
        return  reservationService
                .getReservationsForRoom(id)
                .stream()
                .map(r -> new ReservationResponse(
                        r.getId(),
                        r.getGuest().getFirstName() + " " + r.getGuest().getLastName(),
                        r.getRoom().getRoomNumber(),
                        r.getCheckIn(),
                        r.getCheckOut(),
                        r.getTotalPrice(),
                        r.getStatus()
                ))
                .toList();
    }
    @GetMapping("/guest/{guestId}")
    public GuestReservationResponse  getReservationsForGuest(@PathVariable Long guestId){
        Guest guest = guestService.findGuestById(guestId);
        List<Reservation> reservations = reservationService.getReservationsForGuest(guestId);
        List<ReservationSummary> summaries = reservations
                .stream()
                .map(r -> new ReservationSummary(
                        r.getId(),
                        r.getCheckIn(),
                        r.getCheckOut(),
                        r.getTotalPrice(),
                        r.getStatus()
                )).toList();
        return new GuestReservationResponse(
                guest.getId(),
                guest.getFirstName() + " " + guest.getLastName(),
                summaries
        );
    }
    @PostMapping("/update")
    public ReservationResponse updateReservation (@RequestBody @Valid UpdateReservationRequest request){
        return reservationService.updateReservation(request.reservationId(), request.checkIn(), request.checkOut());
    }
}
