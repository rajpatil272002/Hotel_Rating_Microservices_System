package com.rating.service.RatingService.repo;

import com.rating.service.RatingService.entities.Hotel;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

import java.util.List;

@FeignClient(name="HOTELSERVICE", path = "/hotels")
public interface HotelRepo {
//    @PostMapping
//    public ResponseEntity<Hotel> createHotel(@RequestBody Hotel hotel) ;
//
//    @GetMapping
//    public ResponseEntity<List<Hotel>> getAllHotels() ;

    @GetMapping("/{id}")
    public ResponseEntity<Hotel> getHotelById(@PathVariable String id) ;
}
