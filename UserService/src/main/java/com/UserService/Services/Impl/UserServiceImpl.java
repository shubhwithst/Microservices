package com.UserService.Services.Impl;

import com.UserService.Entities.Hotel;
import com.UserService.Entities.Rating;
import com.UserService.Entities.User;
import com.UserService.Exception.ResourceNotFoundException;
import com.UserService.External.Services.HotelService;
import com.UserService.Repositories.UserRepo;
import com.UserService.Services.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.UUID;

@Service
public class UserServiceImpl implements UserService {

    @Autowired
    private UserRepo userRepo;

    @Autowired
    private RestTemplate restTemplate;

    @Autowired
    private HotelService hotelService;


    @Override
    public User saveUser(User user) {
        String randomUserId = UUID.randomUUID().toString();
        user.setUserId(randomUserId);
        return userRepo.save(user);
    }

    @Override
    public List<User> getAllUser() {
        return userRepo.findAll();
    }

    @Override
    public User getUser(String userId) {
        User user = userRepo.findById(userId).orElseThrow(() -> new ResourceNotFoundException("Not Found !!! " + userId));
        // http://localhost:8083/ratings/users/5b8b23e3-346f-429d-a288-ecab6b5f03ce
        Rating[] usersRating = restTemplate.getForObject("http://RATING-SERVICE/ratings/users/" + user.getUserId(), Rating[].class);
        assert usersRating != null;
        List<Rating> ratings = Arrays.stream(usersRating).toList();

        List<Rating> ratingList = ratings.stream().map(rating -> {
            // Api call to Hotel services
            // ResponseEntity<Hotel> forEntity = restTemplate.getForEntity("http://HOTEL-SERVICE/hotels/" + rating.getHotelId(), Hotel.class);
            // Hotel hotel = forEntity.getBody();
            Hotel hotel = hotelService.getHotel(rating.getHotelId());
            // Set the hotel to rating
            rating.setHotel(hotel);
            // Return the rating
            return rating;
        }).toList();

        // http://localhost:8082/hotels/51fd9b59-379b-431d-ac3b-933bd3cc8d4d

        user.setRatings(ratingList);
        return user;

    }
}
