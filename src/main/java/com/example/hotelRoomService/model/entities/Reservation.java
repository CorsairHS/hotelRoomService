package com.example.hotelRoomService.model.entities;

import com.example.hotelRoomService.model.enums.ReservationStatus;
import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDate;

@Entity
@Table(name="Reservation")
@Data
@RequiredArgsConstructor
@NoArgsConstructor
public class Reservation {
    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private Long id;

    @ManyToOne
    @JoinColumn(name="GUEST_ID")
    @NonNull
    private Guest guest;

    @ManyToOne
    @JoinColumn(name="ROOM_ID")
    @NonNull
    private Room room;

    @Column(name="CHECK_IN")
    @NonNull
    private LocalDate checkIn;

    @Column(name="CHECK_OUT")
    @NonNull
    private LocalDate checkOut;

    @Column(name="TOTAL_PRICE")
    @NonNull
    private double totalPrice;

    @Column(name="RESERVATION_STATUS")
    @Enumerated(EnumType.STRING)
    @NonNull
    private ReservationStatus status;

    @OneToOne
    @JoinColumn(name = "payment_id")
    Payment payment;
}
