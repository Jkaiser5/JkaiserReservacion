package com.unu.reservation.Service.Impl;

import com.unu.reservation.Model.Domain.User;
import com.unu.reservation.Model.Dto.UserDto;
import com.unu.reservation.Repository.UserRepository;
import com.unu.reservation.Service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.UUID;

@Service
public class UserServiceImpl implements UserService {

    @Autowired
    private UserRepository userRepository;

    public UserServiceImpl(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    @Override
    public List<UserDto> findAll() {
        return userRepository.findAll();
    }

    @Override
    public UserDto findByUsername(String username) {
        return userRepository.findByUsername(username);
    }

    @Override
    public UserDto findByEmail(String email) {
        return userRepository.findByEmail(email);
    }

    @Override
    public UserDto findById(UUID id) {
        return userRepository.findById(id);
    }

    @Override
    public UserDto save(UserDto user) {
        return userRepository.save(user);
    }

    @Override
    public UserDto update(UUID id, UserDto user) {
        return userRepository.save(id,user);
    }

    @Override
    public UserDto update(UUID id, String username, String password) {
        return userRepository.save(id,username,password);
    }

    @Override
    public void delete(UUID id) {
        userRepository.deleteById(id);
    }
}
