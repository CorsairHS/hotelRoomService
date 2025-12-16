package com.example.hotelRoomService.service;

import com.example.hotelRoomService.dto.response.PaymentResponse;
import com.example.hotelRoomService.exception.PaymentAlreadyExistsException;
import com.example.hotelRoomService.model.entities.Payment;
import com.example.hotelRoomService.model.entities.Reservation;
import com.example.hotelRoomService.model.enums.PaymentMethod;
import com.example.hotelRoomService.model.enums.PaymentStatus;
import com.example.hotelRoomService.repository.PaymentRepository;
import com.example.hotelRoomService.repository.ReservationRepository;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;

@RequiredArgsConstructor
@Service
public class PaymentService {
    private final PaymentRepository paymentRepo;
    private final ReservationRepository reservationRepo;

    @Transactional
    public PaymentResponse createPayment(Long reservationId, PaymentMethod paymentMethod) {
        Reservation reservation = reservationRepo.findById(reservationId)
                .orElseThrow(() -> new IllegalArgumentException(
                        "Reservation with id:" + reservationId + " not found"));
        if (reservation.getPayment() != null) {
            throw new PaymentAlreadyExistsException("Reservation with Id:" + reservationId + " already has payment.");
        }
        PaymentStatus status = PaymentStatus.PENDING;
        Payment payment = new Payment
                (   reservation,
                    reservation.getTotalPrice(),
                    paymentMethod,
                    status,
                    LocalDateTime.now()
                );

        //simulate the payment
        if (Math.random() > 0.1) {
            status = PaymentStatus.PAID;
            payment.setPaymentStatus(status);
        } else {
            status = PaymentStatus.FAILED;
            payment.setPaymentStatus(status);
        }
        Payment saved = paymentRepo.save(payment);
        reservation.setPayment(saved);
        reservationRepo.save(reservation);
        if (status.equals(PaymentStatus.PAID)) {
            return new PaymentResponse(
                    saved.getId(),
                    saved.getReservation().getId(),
                    saved.getReservation().getTotalPrice(),
                    saved.getPaymentStatus(),
                    "Payment processed successfully."
            );
        } else {
            return new PaymentResponse(
                    saved.getId(),
                    saved.getReservation().getId(),
                    saved.getReservation().getTotalPrice(),
                    saved.getPaymentStatus(),
                    "Payment failed");
        }
    }
}
