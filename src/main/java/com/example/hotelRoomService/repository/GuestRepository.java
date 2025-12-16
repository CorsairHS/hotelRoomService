package com.example.hotelRoomService.repository;

import com.example.hotelRoomService.model.entities.Guest;
import org.springframework.data.jpa.repository.JpaRepository;


public interface GuestRepository extends JpaRepository <Guest, Long> {
    Guest findByEmail(String email);
}
