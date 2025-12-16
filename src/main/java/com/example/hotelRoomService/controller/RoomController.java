package com.example.hotelRoomService.controller;

import com.example.hotelRoomService.dto.response.RoomAvailabilityResponse;
import com.example.hotelRoomService.dto.response.RoomsAvailabilityResponse;
import com.example.hotelRoomService.model.entities.Room;
import com.example.hotelRoomService.service.RoomService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.List;

@RestController
@RequestMapping("/rooms")
@RequiredArgsConstructor
public class RoomController {
    private final RoomService roomService;

    @PostMapping
    public Room createRoom(@RequestBody @Valid Room room) {
        return roomService.addRoom(room);
    }
    @DeleteMapping("/{roomNumber}")
    public void deleteRoom(@PathVariable int roomNumber) {
        roomService.deleteRoom(roomNumber);
    }
    @GetMapping
    public List<Room> getRooms(){
        return roomService.findAllRooms();
    }
    @GetMapping("/{roomNumber}")
    public Room getRoomByRoomNumber(@PathVariable int roomNumber){
        return roomService.findRoomByNumber(roomNumber);
    }
    @GetMapping("/{roomNumber}/availability")
    public RoomAvailabilityResponse checkAvailabilityOfRoom(
            @PathVariable int roomNumber,
            @RequestParam LocalDate from,
            @RequestParam LocalDate to
    ) {
        return roomService.checkRoomAvailability(roomNumber, from, to);
    }
    @GetMapping("/availability")
    public List<RoomsAvailabilityResponse> checkAvailability(
            @RequestParam LocalDate from,
            @RequestParam LocalDate to
    ) {
        return roomService.findAvailableRooms(from, to);
    }
}
