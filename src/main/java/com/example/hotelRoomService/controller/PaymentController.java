package com.example.hotelRoomService.controller;

import com.example.hotelRoomService.dto.request.PaymentRequest;
import com.example.hotelRoomService.dto.response.PaymentResponse;
import com.example.hotelRoomService.repository.PaymentRepository;
import com.example.hotelRoomService.service.PaymentService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/payments")
@RequiredArgsConstructor
public class PaymentController {
    private final PaymentService paymentService;

    @PostMapping
    public PaymentResponse pay(@RequestBody @Valid PaymentRequest request){
        return paymentService.createPayment(request.reservationId(), request.paymentMethod());
    }
}
