package com.UserService;

import com.UserService.Entities.Rating;
import com.UserService.External.Services.RatingService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

@SpringBootTest
class UserServiceApplicationTests {

	@Autowired
	private RatingService ratingService;

	@Test
	void contextLoads() {
	}

//	@Test
//	void createRating(){
//		Rating rating = Rating.builder()
//				.feedback("This is testing of feign client !!!")
//				.userId("")
//				.hotelId("")
//				.rating(9)
//				.build();
//		Rating savedRating = ratingService.createRating(rating);
//		System.out.println("new Rating created");
//
//	}
}
