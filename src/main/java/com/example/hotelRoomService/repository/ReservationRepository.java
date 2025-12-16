package com.example.hotelRoomService.repository;

import com.example.hotelRoomService.model.entities.Guest;
import com.example.hotelRoomService.model.entities.Reservation;
import com.example.hotelRoomService.model.entities.Room;
import com.example.hotelRoomService.model.enums.ReservationStatus;
import jakarta.transaction.Transactional;
import org.springframework.data.jpa.repository.JpaRepository;

import java.time.LocalDate;
import java.util.List;

public interface ReservationRepository extends JpaRepository<Reservation, Long> {

    List<Reservation> findByGuest(Guest guest);
    List<Reservation> findByRoom(Room room);
    List<Reservation> findByRoomAndStatusNot(Room room, ReservationStatus status);
    List<Reservation> findByStatusAndCheckOut(ReservationStatus status, LocalDate checkOut);
    List<Reservation> findByStatusInAndCheckOutBefore(List<ReservationStatus> statuses, LocalDate threshold);
    List<Reservation> findByRoomAndStatusNotIn(Room room, List<ReservationStatus> statuses);
    List<Reservation> findByRoomAndStatus(Room room, ReservationStatus status);

}
