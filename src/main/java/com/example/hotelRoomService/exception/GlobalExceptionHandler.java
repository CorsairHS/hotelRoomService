package com.example.hotelRoomService.exception;

import com.example.hotelRoomService.dto.error.ErrorResponse;
import jakarta.servlet.http.HttpServletRequest;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.time.LocalDateTime;

@RestControllerAdvice
public class GlobalExceptionHandler {
    @ExceptionHandler(RoomNotAvailableException.class)
    @ResponseStatus(HttpStatus.CONFLICT)
    public ErrorResponse handleRoomNotAvailableException(RoomNotAvailableException ex, HttpServletRequest request) {
        return new ErrorResponse(ex.getErrorCode(), ex.getMessage(), HttpStatus.CONFLICT.value(), LocalDateTime.now(), request.getServletPath());
    }

    @ExceptionHandler(ReservationAlreadyCancelledException.class)
    @ResponseStatus(HttpStatus.CONFLICT)
    public ErrorResponse ReservationAlreadyCancelledException(ReservationAlreadyCancelledException ex, HttpServletRequest request) {
        return new ErrorResponse(ex.getErrorCode(), ex.getMessage(), HttpStatus.CONFLICT.value(), LocalDateTime.now(), request.getServletPath());
    }
    @ExceptionHandler(PaymentAlreadyExistsException.class)
    @ResponseStatus(HttpStatus.CONFLICT)
    public ErrorResponse PaymentAlreadyExistsException(PaymentAlreadyExistsException ex, HttpServletRequest request) {
        return new ErrorResponse(ex.getErrorCode(), ex.getMessage(), HttpStatus.CONFLICT.value(), LocalDateTime.now(), request.getServletPath());
    }
    @ExceptionHandler(TooLateToCancelException.class)
    @ResponseStatus(HttpStatus.CONFLICT)
    public ErrorResponse TooLateToCancelException(TooLateToCancelException ex, HttpServletRequest request) {
        return new ErrorResponse(ex.getErrorCode(), ex.getMessage(), HttpStatus.CONFLICT.value(), LocalDateTime.now(), request.getServletPath());
    }
}
