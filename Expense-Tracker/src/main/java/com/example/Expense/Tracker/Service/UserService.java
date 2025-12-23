package com.example.Expense.Tracker.Service;


import com.example.Expense.Tracker.Entity.User;
import com.example.Expense.Tracker.Repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class UserService {

    @Autowired
    private UserRepository userRepository;

    public User createUser(User user){
        return userRepository.save(user);
    }

    public List<User> getAllUsers(){
        return userRepository.findAll();
    }

    public User getUserById(Long userId){
        return userRepository.findById(userId)
                .orElseThrow(() -> new RuntimeException("The User not found for this userId "+userId));
    }

    public User updateUser(Long userId,User userDetails){
        User user = getUserById(userId);
        user.setName(userDetails.getName());
        user.setPassword(userDetails.getPassword());
        user.setEmail(userDetails.getEmail());
        return userRepository.save(user);
    }

    public void deleteUser(Long userId){
        User user = getUserById(userId);
        userRepository.delete(user);
    }
}
