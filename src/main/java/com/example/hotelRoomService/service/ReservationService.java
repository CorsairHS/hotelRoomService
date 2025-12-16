package com.example.hotelRoomService.service;

import com.example.hotelRoomService.dto.response.ReservationResponse;
import com.example.hotelRoomService.exception.PaymentAlreadyExistsException;
import com.example.hotelRoomService.exception.ReservationAlreadyCancelledException;
import com.example.hotelRoomService.exception.RoomNotAvailableException;
import com.example.hotelRoomService.exception.TooLateToCancelException;
import com.example.hotelRoomService.model.entities.Guest;
import com.example.hotelRoomService.model.entities.Reservation;
import com.example.hotelRoomService.model.entities.Room;
import com.example.hotelRoomService.model.enums.PaymentStatus;
import com.example.hotelRoomService.model.enums.ReservationStatus;
import com.example.hotelRoomService.repository.GuestRepository;
import com.example.hotelRoomService.repository.ReservationRepository;
import com.example.hotelRoomService.repository.RoomRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.time.temporal.ChronoUnit;
import java.util.List;
import java.util.Optional;

@RequiredArgsConstructor
@Service
public class ReservationService {
    private final ReservationRepository reservationRepo;
    private final RoomRepository roomRepo;
    private final GuestRepository guestRepo;

    public ReservationResponse createReservation(Long guestId, Long roomId, LocalDate checkIn, LocalDate checkOut) {
        Optional<Guest> guest = guestRepo.findById(guestId);
        Optional<Room> room = roomRepo.findById(roomId);

        if (guest.isEmpty()) {
            throw new IllegalArgumentException("Guest with associated Id:" + guestId + " does not exist.");
        }
        if (room.isEmpty()) {
            throw new IllegalArgumentException("Room with associated Id: " + roomId + " does not exist.");
        }
        if (!checkIn.isBefore(checkOut)) {
            throw new IllegalArgumentException("check-in must be before check-out");
        }
        List<Reservation> activeReservations =
                reservationRepo.findByRoomAndStatusNot(room.get(), ReservationStatus.CANCELLED);

        for (Reservation r : activeReservations) {
            boolean overlaps = r.getCheckIn().isBefore(checkOut) && checkIn.isBefore(r.getCheckOut());
            if (overlaps) {
                throw new RoomNotAvailableException("Room not available");
            }
        }

        double totalPrice = room.get().getPricePerNight() * (ChronoUnit.DAYS.between(checkIn, checkOut));

        ReservationStatus status = ReservationStatus.ACTIVE;

        Reservation reservation = new Reservation(guest.get(), room.get(), checkIn, checkOut, totalPrice, status);

        Reservation saved = reservationRepo.save(reservation);
        return new ReservationResponse(
                saved.getId(),
                saved.getGuest().getFirstName() + " "+  saved.getGuest().getLastName(),
                saved.getRoom().getRoomNumber(),
                saved.getCheckIn(),
                saved.getCheckOut(),
                saved.getTotalPrice(),
                saved.getStatus()
        );
    }

    public void cancelReservation(Long reservationId) {
        Optional<Reservation> reservation = reservationRepo.findById(reservationId);
        if (reservation.isEmpty()) {
            throw new IllegalArgumentException("There is no reservation with associated id: " + reservationId);
        }
        Reservation reservationExtracted = reservation.get();
        if (reservationExtracted.getStatus() == ReservationStatus.CANCELLED) {
            throw new ReservationAlreadyCancelledException("Reservation is already cancelled.");
        }
        if (reservationExtracted.getStatus() == ReservationStatus.COMPLETED) {
            throw new IllegalStateException("Reservation is already completed.");
        }
        if (LocalDate.now().isAfter(reservationExtracted.getCheckIn()) || LocalDate.now().equals(reservationExtracted.getCheckIn())){
            throw new TooLateToCancelException("It's to late to cancel");
        }
        if (reservationExtracted.getPayment() != null && reservationExtracted.getPayment().getPaymentStatus() == PaymentStatus.PAID){
            reservationExtracted.getPayment().setPaymentStatus(PaymentStatus.REFUNDED);
        }

        reservationExtracted.setStatus(ReservationStatus.CANCELLED);
        reservationRepo.save(reservationExtracted);
    }

    public List<Reservation> getReservationsForRoom(Long roomId) {
        Optional<Room> room = roomRepo.findById(roomId);
        if (room.isEmpty()) {
            throw new IllegalArgumentException("Room with associated Id: " + roomId + " does not exist.");
        }
        return reservationRepo.findByRoom(room.get());
    }

    public List<Reservation> getReservationsForGuest(Long guestId) {
        Optional<Guest> guest = guestRepo.findById(guestId);
        if (guest.isEmpty()) {
            throw new IllegalArgumentException("Guest with associated Id:" + guestId + " does not exist.");
        }
        return reservationRepo.findByGuest(guest.get());
    }

    public ReservationResponse updateReservation(Long reservationId, LocalDate updatedCheckIn, LocalDate updatedCheckOut){
        Optional<Reservation> reservation = reservationRepo.findById(reservationId);
        if (reservation.isEmpty()) {
            throw new IllegalArgumentException("There is no reservation with associated id: " + reservationId);
        }
        Reservation reservationExtracted = reservation.get();
        Room room = reservationExtracted.getRoom();

        if (reservationExtracted.getStatus() == ReservationStatus.CANCELLED) {
            throw new ReservationAlreadyCancelledException("Reservation is already cancelled.");
        }
        if (reservationExtracted.getStatus() == ReservationStatus.COMPLETED) {
            throw new IllegalStateException("Reservation is already completed.");
        }
        if (!updatedCheckIn.isBefore(updatedCheckOut)) {
            throw new IllegalArgumentException("check-in must be before check-out");
        }
        if (!LocalDate.now().isBefore(reservationExtracted.getCheckIn())) {
            throw new TooLateToCancelException("It's too late to update the reservation.");
        }
        if (reservationExtracted.getPayment().getPaymentStatus().equals(PaymentStatus.PAID)){
            throw new PaymentAlreadyExistsException("Cannot update reservation after payment is completed — call support");
        }

        List<Reservation> activeReservations =
                reservationRepo.findByRoomAndStatus(room, ReservationStatus.ACTIVE);
        for (Reservation r : activeReservations) {
            if (r.getId().equals(reservationExtracted.getId()))
                continue;
            boolean overlaps = r.getCheckIn().isBefore(updatedCheckOut) && updatedCheckIn.isBefore(r.getCheckOut());
            if (overlaps) {
                throw new RoomNotAvailableException("Room not available");
            }
        }
        double totalPrice = room.getPricePerNight() * (ChronoUnit.DAYS.between(updatedCheckIn, updatedCheckOut));


        reservationExtracted.setCheckIn(updatedCheckIn);
        reservationExtracted.setCheckOut(updatedCheckOut);
        reservationExtracted.setTotalPrice(totalPrice);

        reservationRepo.save(reservationExtracted);
        return new ReservationResponse(
                reservationExtracted.getId(),
                reservationExtracted.getGuest().getFirstName() + " " +  reservationExtracted.getGuest().getLastName(),
                reservationExtracted.getRoom().getRoomNumber(),
                reservationExtracted.getCheckIn(),
                reservationExtracted.getCheckOut(),
                reservationExtracted.getTotalPrice(),
                reservationExtracted.getStatus());
    }

}
