package com.ecommerce.services;

import com.ecommerce.dtos.UserDto;
import com.ecommerce.models.User;
import com.ecommerce.repositories.UserRepository;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
public class UserServiceImpl implements UserService {

    @Autowired
    private UserRepository userRepository;

    // --- Utility method to convert User to UserDto ---
    private UserDto convertToDto(User user) {
        UserDto dto = new UserDto();
        BeanUtils.copyProperties(user, dto);
        dto.setPassword(null); // IMPORTANT: Never expose the password
        return dto;
    }

    // =========================================================
    // MODIFIED & EXISTING METHODS
    // =========================================================

    @Override
    public UserDto registerUser(UserDto userDto) {
        // Check if user already exists
        Optional<User> existingUser = userRepository.findByEmail(userDto.getEmail());
        if (existingUser.isPresent()) {
            throw new RuntimeException("User with this email already exists");
        }

        User user = new User();
        BeanUtils.copyProperties(userDto, user);
        
        user = userRepository.save(user);
        
        return convertToDto(user);
    }

    @Override
    public UserDto loginUser(UserDto userDto) {
        // Find user by email
        Optional<User> userOptional = userRepository.findByEmail(userDto.getEmail());
        
        if (!userOptional.isPresent()) {
            throw new RuntimeException("Invalid email or password");
        }
        
        User user = userOptional.get();
        
        // Verify password
        if (!user.getPassword().equals(userDto.getPassword())) {
            throw new RuntimeException("Invalid email or password");
        }
        
        // Login successful - return user data
        return convertToDto(user);
    }

    @Override
    public UserDto getUserById(Long userId) {
        User user = userRepository.findById(userId).orElse(null);
        if (user == null) {
            return null;
        }
        return convertToDto(user);
    }

    @Override
    public UserDto updateUser(Long userId, UserDto userDto) {
        User user = userRepository.findById(userId).orElse(null);
        if (user == null) {
            return null;
        }
        
        // Update fields
        if (userDto.getPassword() != null && !userDto.getPassword().isEmpty()) {
            // Note: Password should be hashed/encoded in production
            user.setPassword(userDto.getPassword());
        }
        if (userDto.getFullName() != null) {
            user.setFullName(userDto.getFullName());
        }
        if (userDto.getPhone() != null) {
            user.setPhone(userDto.getPhone());
        }
        if (userDto.getRole() != null) {
            user.setRole(userDto.getRole());
        }
        
        user = userRepository.save(user);
        
        return convertToDto(user);
    }

    // =========================================================
    // NEW METHODS ADDED FOR ADMIN PANEL FUNCTIONALITY
    // =========================================================

    /**
     * Retrieves all users from the database.
     * Required for the GET /api/users endpoint.
     */
    @Override
    public List<UserDto> getAllUsers() {
        // Find all users
        List<User> users = userRepository.findAll();
        
        // Map List<User> to List<UserDto> and return
        return users.stream()
                .map(this::convertToDto)
                .collect(Collectors.toList());
    }

    /**
     * Deletes a user by ID.
     * Required for the DELETE /api/users/{id} endpoint.
     */
    @Override
    public void deleteUser(Long userId) {
        if (!userRepository.existsById(userId)) {
            throw new RuntimeException("User not found with ID: " + userId);
        }
        // Note: The DataIntegrityViolationException handling is in the UserController.
        userRepository.deleteById(userId);
    }
}