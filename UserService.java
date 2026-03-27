package com.rediscachedemo.service;

import com.rediscachedemo.model.User;
import com.rediscachedemo.repository.UserRepository;
import org.springframework.cache.annotation.CacheEvict;
import org.springframework.cache.annotation.CachePut;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.stereotype.Service;

@Service
public class UserService {

    private final UserRepository userRepository;

    public UserService(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    public User saveUser(User user) {
        return userRepository.save(user);
    }

    @Cacheable(value="users", key="#id")
    public User getUserById(Long id){
        System.out.println("Fetching User from DB");
        return userRepository.findById(id).orElse(null);
    }

    @CachePut(value = "users", key = "#users.id")
    public User updateUser( Long id, User user){
        System.out.println("Updating User in DB");
        return userRepository.findById(id).orElse(null);
    }

    @CacheEvict(value="users", key = "#id")
    public void deleteUser(Long id) {
        System.out.println("Deleting user from DB" +id);
    }

}
