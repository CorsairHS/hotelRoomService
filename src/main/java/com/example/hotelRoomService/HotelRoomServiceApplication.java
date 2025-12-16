package com.example.hotelRoomService;

import com.example.hotelRoomService.service.RoomService;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.scheduling.annotation.EnableScheduling;

import java.time.LocalDate;

@SpringBootApplication
@EnableScheduling
public class HotelRoomServiceApplication {

    public static void main(String[] args) {
		SpringApplication.run(HotelRoomServiceApplication.class, args);
        System.out.println(LocalDate.now());
	}
}
