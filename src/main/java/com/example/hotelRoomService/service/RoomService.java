package com.example.hotelRoomService.service;

import com.example.hotelRoomService.dto.response.RoomAvailabilityResponse;
import com.example.hotelRoomService.dto.response.RoomsAvailabilityResponse;
import com.example.hotelRoomService.exception.RoomNotAvailableException;
import com.example.hotelRoomService.model.entities.Reservation;
import com.example.hotelRoomService.model.entities.Room;
import com.example.hotelRoomService.model.enums.ReservationStatus;
import com.example.hotelRoomService.model.enums.RoomType;
import com.example.hotelRoomService.repository.ReservationRepository;
import com.example.hotelRoomService.repository.RoomRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.time.temporal.ChronoUnit;
import java.util.ArrayList;
import java.util.List;

@RequiredArgsConstructor
@Service
public class RoomService {
    private final RoomRepository roomRepo;
    private final ReservationRepository reservationRepo;

    public Room addRoom(Room room) {
        if (roomRepo.findRoomByRoomNumber(room.getRoomNumber()) != null) {
            throw new IllegalArgumentException("Room with number " + room.getRoomNumber() + " already exists.");
        }
        roomRepo.save(room);
        return room;
    }

    public void deleteRoom(int roomNumber) {
        Room room = roomRepo.findRoomByRoomNumber(roomNumber);
        if (room == null) {
            throw new IllegalArgumentException("Room with number " + roomNumber + " does not exist.");
        }
        roomRepo.delete(room);
    }

    public Room findRoomByNumber(int roomNumber) {
        Room room = roomRepo.findRoomByRoomNumber(roomNumber);
        if (room == null) {
            throw new IllegalArgumentException("Room with number " + roomNumber + " does not exist.");
        }
        return room;
    }

    public Room findRoomByType(RoomType roomType) {
        Room room = roomRepo.findRoomByRoomType(roomType);
        if (room == null) {
            throw new IllegalArgumentException("Room with roomType " + roomType + " does not exist.");
        }
        return room;
    }

    public List<Room> findAllRooms() {
        return roomRepo.findAll();
    }

    public RoomAvailabilityResponse checkRoomAvailability(int roomNumber, LocalDate checkIn, LocalDate checkOut) {
        if (!checkIn.isBefore(checkOut)) {
            throw new IllegalArgumentException("check-in must be before check-out");
        }
        Room room = roomRepo.findRoomByRoomNumber(roomNumber);
        if (room == null) {
            throw new RoomNotAvailableException("Room with room Number: " + roomNumber + " does not exist.");
        }
        List<Reservation> activeReservations =
                reservationRepo.findByRoomAndStatusNot(room, ReservationStatus.CANCELLED);
        for (Reservation r : activeReservations) {
            boolean overlaps = r.getCheckIn().isBefore(checkOut) && checkIn.isBefore(r.getCheckOut());
            if (overlaps) {
                return new RoomAvailabilityResponse(
                        roomNumber,
                        false,
                        "Room is booked for the desired period."
                );
            }
        }
        return new RoomAvailabilityResponse(
                roomNumber,
                true,
                "Room is not booked for the desired period."
        );
    }

    public List<RoomsAvailabilityResponse> findAvailableRooms(LocalDate checkIn, LocalDate checkOut) {
        if (!checkIn.isBefore(checkOut)) {
            throw new IllegalArgumentException("check-in must be before check-out");
        }
        List<Room> rooms = roomRepo.findAll();
        List<RoomsAvailabilityResponse> available = new ArrayList<>();
        for (Room room : rooms) {
            List<Reservation> activeReservations = reservationRepo.findByRoomAndStatusNotIn(room, List.of(ReservationStatus.CANCELLED, ReservationStatus.COMPLETED));
            boolean overlapFound = false;
            for (Reservation r : activeReservations) {
                boolean overlaps = r.getCheckIn().isBefore(checkOut) && checkIn.isBefore(r.getCheckOut());
                if (overlaps) {
                    overlapFound = true;
                    break;
                }
            } if (!overlapFound){
                available.add(new RoomsAvailabilityResponse(room.getRoomNumber(), room.getRoomType(), room.getCapacity(), room.getPricePerNight()));
            }
        }
        return available;
    }
}
