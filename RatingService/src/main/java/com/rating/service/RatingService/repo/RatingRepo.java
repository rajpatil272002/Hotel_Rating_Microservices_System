package com.rating.service.RatingService.repo;

import com.rating.service.RatingService.entities.Rating;
import org.springframework.data.mongodb.repository.MongoRepository;

import java.util.List;

public interface RatingRepo extends MongoRepository<Rating, String> {
    List<Rating> findByHotelId(String hotelId);
    List<Rating> findByUserId(String userId);
}
