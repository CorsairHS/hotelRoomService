package com.example.hotelRoomService.controller;

import com.example.hotelRoomService.model.entities.Guest;
import com.example.hotelRoomService.service.GuestService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/guests")
@RequiredArgsConstructor
public class GuestController {
    private final GuestService guestService;

    @PostMapping
    public Guest registerGuest(@RequestBody @Valid Guest guest) {
        return guestService.registerGuest(guest);
    }
    @GetMapping
    public List<Guest> getGuests(){
        return guestService.findAllGuests();
    }
    @GetMapping("/{id}")
    public Guest getGuestById(@PathVariable Long id){
        return guestService.findGuestById(id);
    }
    @GetMapping("/{email}")
    public Guest getGuestByEmail(@PathVariable String email){
        return guestService.findGuestByEmail(email);
    }
    @DeleteMapping("/{id}")
    public void deleteGuest(@PathVariable Long id) {
        guestService.deleteGuest(id);
    }
}
