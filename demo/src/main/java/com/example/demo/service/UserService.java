package com.example.demo.service;
import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import com.example.demo.entity.User;
import com.example.demo.repository.UserRepository;

import lombok.Data;
@Service
@Data
public class UserService {
  
    private final UserRepository userRepository;
    public UserService(UserRepository userRepository)
    {
        this.userRepository=userRepository;
    }
    public User createUser(User user)
    {
        return userRepository.save(user);   
    }
    public User getUserById(Long id)
    {
        return userRepository.findById(id).orElse(null);
    }
    public List<User>getAllUsers(){
        return userRepository.findAll();
    }
    public User updateUser(long id, User updatedUser) {
        User existingUser =getUserById(id);
        existingUser.setUsername(updatedUser.getUsername());
        existingUser.setEmail(updatedUser.getEmail());
        
        return userRepository.save(existingUser);
    }
    
    public void deleteUser(Long id)
    {
        userRepository.deleteById(id);
    }
    public Page<User> getPaginatedUsers(Pageable pageable) {
       return userRepository.findAll(pageable);
    }

}
