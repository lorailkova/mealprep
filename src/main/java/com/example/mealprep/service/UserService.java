package com.example.mealprep.service;

import com.example.mealprep.model.User;
import com.example.mealprep.repository.UserRepository;
import org.springframework.stereotype.Service;

@Service
public class UserService {
    private final UserRepository userRepository;

    public UserService(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    public User getUserById(Long id){
        return  userRepository.findById(id)
                .orElseThrow(()->new RuntimeException("User not found"));
    }

    public User getUserByEmail(String email){
        return userRepository.findByEmail(email)
                .orElseThrow(()->new RuntimeException("User not found"));
    }

    public User createUser(User user){
        return userRepository.save(user);
    }
}
