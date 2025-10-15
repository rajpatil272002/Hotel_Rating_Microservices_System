package com.rating.service.RatingService.services.impl;

import com.rating.service.RatingService.entities.Rating;
import com.rating.service.RatingService.repo.HotelRepo;
import com.rating.service.RatingService.repo.RatingRepo;
import com.rating.service.RatingService.services.RatingService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class RatingServiceImpl implements RatingService {

    @Autowired
    RatingRepo ratingRepo;

    @Autowired
    HotelRepo hotelRepo;

    // helper to populate hotel info
    private void populateHotels(List<Rating> ratings) {
        for (Rating r : ratings) {
            try {
                r.setHotel(hotelRepo.getHotelById(r.getHotelId()).getBody());
            } catch (Exception ex) {
                System.err.println("Failed to fetch hotel for rating " + r.getRatingId() + ": " + ex.getMessage());
                r.setHotel(null);
            }
        }
    }

    @Override
    public Rating createRating(Rating rating) {
        return ratingRepo.save(rating);
    }

    @Override
    public List<Rating> getRatings() {
        List<Rating> ratings = ratingRepo.findAll();
        populateHotels(ratings);
        return ratings;
    }

    @Override
    public List<Rating> getRatingByUserId(String userId) {
        List<Rating> ratings = ratingRepo.findByUserId(userId);
        populateHotels(ratings);
        return ratings;
    }

    @Override
    public List<Rating> getRatingByHotelId(String hotelId) {
        List<Rating> ratings = ratingRepo.findByHotelId(hotelId);
        populateHotels(ratings);
        return ratings;
    }
}
