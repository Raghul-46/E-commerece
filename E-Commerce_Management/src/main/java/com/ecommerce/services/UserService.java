package com.ecommerce.services;

import com.ecommerce.dtos.UserDto;
import java.util.List;

public interface UserService {
    UserDto registerUser(UserDto userDto);
    UserDto loginUser(UserDto userDto);
    UserDto getUserById(Long userId);
    UserDto updateUser(Long userId, UserDto userDto);

    // New methods for Admin Panel
    List<UserDto> getAllUsers(); // <-- Add this
    void deleteUser(Long userId); // <-- Add this
}