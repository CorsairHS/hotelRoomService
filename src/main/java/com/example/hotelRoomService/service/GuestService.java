package com.example.hotelRoomService.service;

import com.example.hotelRoomService.model.entities.Guest;
import com.example.hotelRoomService.repository.GuestRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@RequiredArgsConstructor
@Service
public class GuestService {
    private final GuestRepository guestRepo;


    public Guest registerGuest(Guest guest) {
        if (guestRepo.findByEmail(guest.getEmail()) != null) {
            throw new IllegalArgumentException("Guest with associated email:" + guest.getEmail() + " already exists.");
        }
        return guestRepo.save(guest);
    }
    public Guest findGuestById(Long id){
        Optional<Guest> optional = guestRepo.findById(id);
        if (optional.isEmpty()) {
            throw new IllegalArgumentException("Guest with associated Id:" + id + " does not exist.");
        }
        return optional.get();
    }
    public Guest findGuestByEmail(String email){
        Guest guest = guestRepo.findByEmail(email);
        if (guest == null) {
            throw new IllegalArgumentException("Guest with associated email:" + email + " does not exist.");
        }
        return guest;
    }
    public List<Guest> findAllGuests(){
        return guestRepo.findAll();
    }
    public void deleteGuest(Long id){
        Optional<Guest> optional = guestRepo.findById(id);
        if (optional.get().getListOfReservations().isEmpty()){
            guestRepo.delete(optional.get());
        } else {
            throw new IllegalArgumentException("Can not delete guest with ongoing or planned reservations");
        }
    }
}
