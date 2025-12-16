package com.example.hotelRoomService.schedule;

import com.example.hotelRoomService.model.entities.Reservation;
import com.example.hotelRoomService.model.enums.ReservationStatus;
import com.example.hotelRoomService.repository.ReservationRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

import java.time.LocalDate;
import java.util.List;

@RequiredArgsConstructor
@Component
public class ReservationScheduler {
    private final ReservationRepository reservationRepo;

    @Scheduled(cron = "0 0 0 * * *")
    public void changeReservationStatusToCompleted() {
        LocalDate today = LocalDate.now();
        List<Reservation> reservations = reservationRepo.findByStatusAndCheckOut(ReservationStatus.ACTIVE, today);
        for (Reservation r : reservations) {
            if (r.getCheckOut().equals(today)) {
                r.setStatus(ReservationStatus.COMPLETED);
            }
        }
    }
    @Scheduled(cron = "0 0 3 * * *")
    public void cleanOldReservations() {
        LocalDate today = LocalDate.now();
        LocalDate threshold = today.minusDays(30);
        List<Reservation> reservationsCancelledOrCompleted = reservationRepo.findByStatusInAndCheckOutBefore
                (
                        List.of(ReservationStatus.CANCELLED, ReservationStatus.COMPLETED),
                        threshold
                );
        for (Reservation r : reservationsCancelledOrCompleted) {
            reservationRepo.delete(r);
            System.out.println("Removed reservation :" + r);
        }
    }
}
