package com.user.service.UserService.services;

import com.user.service.UserService.entities.User;

import java.util.List;

public interface UserService {

    //create use
    User saveUser(User user);

    //get all users
    List<User> getAllUsers();

    User getUserById(String userId);
}
