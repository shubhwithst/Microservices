package com.HotelService.Services;

import com.HotelService.Entities.Hotel;

import java.util.List;

public interface HotelService {
    // create
    Hotel crete(Hotel hotel);

    // get all
    List<Hotel> getAll();

    // get Single
    Hotel get(String id);
}
