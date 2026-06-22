package com.hexaware.cms.service;

import java.time.LocalDate;
import java.time.Period;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.hexaware.cms.dto.UserDTO;
import com.hexaware.cms.exception.DuplicateResourceException;
import com.hexaware.cms.exception.InvalidCredentialsException;
import com.hexaware.cms.exception.ResourceNotFoundException;
import com.hexaware.cms.model.User;
import com.hexaware.cms.repository.UserRepository;

@Service
public class UserServiceImpl implements UserService {

    @Autowired
    private UserRepository userRepository;

    @Override
    public User registerUser(UserDTO userDTO) {
        // Check if email already exists
        if (userRepository.existsByEmail(userDTO.getEmail())) {
            throw new DuplicateResourceException("Email already registered: " + userDTO.getEmail());
        }
        // Check if aadhaar already exists
        if (userRepository.existsByAadhaarNumber(userDTO.getAadhaarNumber())) {
            throw new DuplicateResourceException("Aadhaar number already registered");
        }
        // Check if PAN already exists
        if (userRepository.existsByPanNumber(userDTO.getPanNumber())) {
            throw new DuplicateResourceException("PAN number already registered");
        }

        // Map DTO to Entity
        User user = new User();
        user.setName(userDTO.getName());
        user.setEmail(userDTO.getEmail());
        user.setPassword(userDTO.getPassword()); // TODO: hash password using BCrypt
        user.setPhone(userDTO.getPhone());
        user.setAddress(userDTO.getAddress());
        user.setDob(userDTO.getDob());
        user.setAge(Period.between(userDTO.getDob(), LocalDate.now()).getYears());
        user.setAadhaarNumber(userDTO.getAadhaarNumber());
        user.setPanNumber(userDTO.getPanNumber());
        user.setRole(User.Role.valueOf(userDTO.getRole()));

        return userRepository.save(user);
    }

    @Override
    public User loginUser(String email, String password) {
        Optional<User> optional = userRepository.findByEmail(email);
        if (optional.isEmpty()) {
            throw new InvalidCredentialsException("Invalid email or password");
        }
        User user = optional.get();
        // TODO: compare hashed password using BCrypt
        if (!user.getPassword().equals(password)) {
            throw new InvalidCredentialsException("Invalid email or password");
        }
        return user;
    }

    @Override
    public User getUserById(int id) {
        return userRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("User not found with id: " + id));
    }

    @Override
    public User updateUser(int id, UserDTO userDTO) {
        User user = userRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("User not found with id: " + id));

        user.setName(userDTO.getName());
        user.setPhone(userDTO.getPhone());
        user.setAddress(userDTO.getAddress());
        user.setProfilePicture(userDTO.getProfilePicture());

        return userRepository.save(user);
    }

    @Override
    public boolean changePassword(int userId, String oldPassword, String newPassword) {
        User user = userRepository.findById(userId)
                .orElseThrow(() -> new ResourceNotFoundException("User not found with id: " + userId));

        // TODO: compare hashed password using BCrypt
        if (!user.getPassword().equals(oldPassword)) {
            throw new InvalidCredentialsException("Old password is incorrect");
        }
        // TODO: hash new password using BCrypt
        user.setPassword(newPassword);
        userRepository.save(user);
        return true;
    }

    @Override
    public boolean updateProfilePicture(int userId, String picturePath) {
        User user = userRepository.findById(userId)
                .orElseThrow(() -> new ResourceNotFoundException("User not found with id: " + userId));

        user.setProfilePicture(picturePath);
        userRepository.save(user);
        return true;
    }

}