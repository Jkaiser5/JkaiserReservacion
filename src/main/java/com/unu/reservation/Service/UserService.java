package com.unu.reservation.Service;

import com.unu.reservation.Model.Domain.User;
import com.unu.reservation.Model.Dto.UserDto;

import java.util.List;
import java.util.UUID;

public interface UserService   {
    List<UserDto> findAll();
    User findByUsername(String username);
    UserDto findByEmail(String email);
    UserDto findById(UUID id);
    UserDto save (UserDto user);
    UserDto update (UUID id, UserDto user);
    UserDto update(UUID id,String username, String password);
    void delete (UUID id);
}
