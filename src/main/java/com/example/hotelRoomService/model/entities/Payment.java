package com.example.hotelRoomService.model.entities;

import com.example.hotelRoomService.model.enums.PaymentMethod;
import com.example.hotelRoomService.model.enums.PaymentStatus;
import jakarta.persistence.*;
import jakarta.validation.constraints.NotNull;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.NonNull;
import lombok.RequiredArgsConstructor;

import java.time.LocalDateTime;

@Entity
@Table(name="payment")
@Data
@RequiredArgsConstructor
@NoArgsConstructor
public class Payment {
    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    Long id;

    @OneToOne(mappedBy = "payment")
    @NonNull
    Reservation reservation;

    @Column(name="AMOUNT")
    @NonNull
    double amount;

    @Enumerated(EnumType.STRING)
    @Column(name = "PAYMENT_METHOD")
    @NonNull
    PaymentMethod paymentMethod;

    @Enumerated(EnumType.STRING)
    @Column(name = "PAYMENT_STATUS")
    @NonNull
    PaymentStatus paymentStatus;

    @Column(name = "CREATED_AT")
    @NonNull
    LocalDateTime createdAt;
}
