package com.prerana.UserService.service.impl;

import com.prerana.UserService.Entity.User;
import com.prerana.UserService.Entity.Rating;
import com.prerana.UserService.exceptions.ResourceNotFoundException;
import com.prerana.UserService.repository.UserRepository;
import com.prerana.UserService.service.UserService;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import java.util.Arrays;
import java.util.List;
import java.util.Optional;
import java.util.UUID;
import java.util.stream.Collectors;

@Service
public class UserServiceImpl implements UserService {

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private RestTemplate restTemplate;

    @Override
    public User saveUser(User user) {
        String randomUserId = UUID.randomUUID().toString();
        user.setUserId(randomUserId);
        return userRepository.save(user);
    }

    @Override
    public List<User> getAllUser() {
        List<User> users = userRepository.findAll();

        // Fetch ratings for each user
        return users.stream().map(user -> {
            Rating[] ratingsOfUser = restTemplate.getForObject(
                    "http://localhost:8083/ratings/users/" + user.getUserId(),
                    Rating[].class
            );
            if (ratingsOfUser != null) {
                user.setRatings(Arrays.asList(ratingsOfUser));
            }
            return user;
        }).collect(Collectors.toList());
    }

    @Override
    public User getUser(String userId) {
        User user = userRepository.findById(userId)
                .orElseThrow(() -> new ResourceNotFoundException("User not found with id " + userId));

        // Call Rating Service for this specific user
        Rating[] ratingsOfUser = restTemplate.getForObject(
                "http://localhost:8083/ratings/users/" + user.getUserId(),
                Rating[].class
        );

        if (ratingsOfUser != null) {
            user.setRatings(Arrays.asList(ratingsOfUser));
        }

        return user;
    }

    @Override
    public void deleteById(String userId) {
        Optional<User> optionalUser = userRepository.findById(userId);
        if (!optionalUser.isPresent()) {
            throw new ResourceNotFoundException("User not found with id " + userId);
        }
        userRepository.deleteById(userId);
    }
}
