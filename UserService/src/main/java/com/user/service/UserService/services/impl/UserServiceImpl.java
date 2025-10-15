package com.user.service.UserService.services.impl;

import com.user.service.UserService.entities.Rating;
import com.user.service.UserService.entities.User;
import com.user.service.UserService.exceptions.ResourceNotFoundException;
import com.user.service.UserService.feign.RatingsRepo;
import com.user.service.UserService.repo.UserRepo;
import com.user.service.UserService.services.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

@Service
public class UserServiceImpl implements UserService {

    @Autowired
    private UserRepo userRepo;

    @Autowired
    RatingsRepo ratingsRepo;

    @Autowired
    private RestTemplate restTemplate;

    @Override
    public User saveUser(User user) {
        //generate unique userId
        String randomUserId = UUID.randomUUID().toString();
        user.setUserId(randomUserId);
        return userRepo.save(user);
    }

    @Override
    public List<User> getAllUsers() {
        List<User> users = userRepo.findAll();
        for (User user : users) {
            try{
                List<Rating> ratings = ratingsRepo.getRatingsByUserId(user.getUserId());
                user.setRatings(ratings != null ? ratings : new ArrayList<>());
            }catch (Exception ex) {
                System.err.println("Failed to fetch ratings for user " + user.getUserId() + ": " + ex.getMessage());
                user.setRatings(new ArrayList<>());
            }

        }
        return users;
    }

    @Override
    public User getUserById(String userId) {
        User user = userRepo.findById(userId).orElseThrow(() -> new ResourceNotFoundException("User with given id is not found !!! : "+userId));
        try {
            List<Rating> ratings = ratingsRepo.getRatingsByUserId(userId);
            user.setRatings(ratings != null ? ratings : new ArrayList<>());
        } catch (Exception ex) {
            System.err.println("Warning: failed to fetch ratings for user " + userId + ": " + ex.getMessage());
            user.setRatings(new ArrayList<>());
        }
        return user;
    }
}
