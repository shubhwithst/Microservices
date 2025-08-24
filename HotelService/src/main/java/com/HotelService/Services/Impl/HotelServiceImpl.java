package com.HotelService.Services.Impl;

import com.HotelService.Entities.Hotel;
import com.HotelService.Exceptions.ResourceNotFoundException;
import com.HotelService.Repositories.HotelRepo;
import com.HotelService.Services.HotelService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.UUID;

@Service
public class HotelServiceImpl implements HotelService {

    @Autowired
    private HotelRepo hotelRepo;

    @Override
    public Hotel crete(Hotel hotel) {
        String randomID = UUID.randomUUID().toString();
        hotel.setId(randomID);
        return hotelRepo.save(hotel);
    }

    @Override
    public List<Hotel> getAll() {
        return hotelRepo.findAll();
    }

    @Override
    public Hotel get(String id) {
        return hotelRepo.findById(id).orElseThrow(() -> new ResourceNotFoundException("Hotel with given Id is not found !!! "));
    }
}
