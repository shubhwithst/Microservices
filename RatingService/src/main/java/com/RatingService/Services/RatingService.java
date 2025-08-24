package com.RatingService.Services;

import com.RatingService.Entities.Rating;

import java.util.List;

public interface RatingService {

    // Create
    Rating create(Rating rating);

    // get all rating
    List<Rating> getRatings();

    // get all by userId
    List<Rating> getRatingByUserId(String userId);

    // get all by Hotel
    List<Rating> getRatingByHotelId(String hotelId);
}
