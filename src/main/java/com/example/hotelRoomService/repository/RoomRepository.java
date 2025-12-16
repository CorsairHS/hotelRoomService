package com.example.hotelRoomService.repository;

import com.example.hotelRoomService.model.entities.Room;
import com.example.hotelRoomService.model.enums.RoomType;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface RoomRepository extends JpaRepository<Room, Long> {
    Room findRoomByRoomNumber(int roomNumber);
    Room findRoomByRoomType (RoomType roomType);
}
