package com.example.hotelRoomService.model.entities;

import com.example.hotelRoomService.model.enums.RoomType;
import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import lombok.Data;
import lombok.RequiredArgsConstructor;

import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name="ROOM")
@Data
@RequiredArgsConstructor
public class Room {
    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private Long id;

    @Column(name="ROOM_NUMBER")
    private int roomNumber;

    @Column(name="ROOM_TYPE")
    @Enumerated(EnumType.STRING)
    private RoomType roomType;

    @Column(name="PRICE_PER_NIGHT")
    private double pricePerNight;

    @Column(name="CAPACITY")
    private int capacity;

    @OneToMany(mappedBy = "room")
    @JsonIgnore
    private List<Reservation> listOfReservations = new ArrayList<>();
}
