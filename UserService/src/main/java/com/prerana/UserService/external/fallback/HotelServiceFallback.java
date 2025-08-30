package com.prerana.UserService.external.fallback;

import com.prerana.UserService.external.HotelService;
import com.prerana.UserService.Entity.Hotel; // Ensure this matches your real package
import org.springframework.stereotype.Component;

@Component
public class HotelServiceFallback implements HotelService {

    @Override
    public Hotel getHotel(String hotelId) {
        return Hotel.builder()
                .hotelId("0000")
                .name("Dummy Hotel")
                .location("N/A")
                .about("Fallback response as Hotel service is down")
                .build();
    }
}
