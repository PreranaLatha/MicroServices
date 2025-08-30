package com.prerana.UserService.service;

import com.prerana.UserService.Entity.User;
import java.util.List;

public interface UserService {

    // create user
    User saveUser(User user);

    // get all users
    List<User> getAllUser();

    // get single user by Id
    User getUser(String userId);

    // delete user by Id
    void deleteById(String userId);
}
