package com.example.events_management.Service;

import com.example.events_management.entities.User;
import com.example.events_management.Repo.UserRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class UserService {

    @Autowired
    private UserRepo userRepo;

    public User createUser(User user) {
        return userRepo.saveAndFlush(user);
    }

    public List<User> getAllUsers() {
        return userRepo.findAll();
    }
}

