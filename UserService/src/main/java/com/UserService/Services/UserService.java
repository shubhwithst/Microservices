package com.UserService.Services;

import com.UserService.Entities.User;

import java.util.List;

public interface UserService {

    // create
    User saveUser(User user);

    // get all user
    List<User> getAllUser();

    // Get single user
    User getUser(String userId);
}
