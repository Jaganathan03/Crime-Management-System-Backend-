package com.hexaware.cms.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import jakarta.validation.Valid;

import com.hexaware.cms.dto.UserDTO;
import com.hexaware.cms.model.User;
import com.hexaware.cms.service.UserService;

@RestController
@RequestMapping("/api/users")
public class UserController {

    @Autowired
    private UserService userService;

    // Register a new citizen
    // POST /api/users/register
    @PostMapping("/register")
    public ResponseEntity<User> registerUser(@Valid @RequestBody UserDTO userDTO) {
        User user = userService.registerUser(userDTO);
        return new ResponseEntity<>(user, HttpStatus.CREATED);
    }

    // Login for all actors
    // POST /api/users/login?email=xxx&password=xxx
    @PostMapping("/login")
    public ResponseEntity<User> loginUser(@RequestParam String email,
                                           @RequestParam String password) {
        User user = userService.loginUser(email, password);
        return new ResponseEntity<>(user, HttpStatus.OK);
    }

    // Get user profile by id
    // GET /api/users/{id}
    @GetMapping("/{id}")
    public ResponseEntity<User> getUserById(@PathVariable int id) {
        User user = userService.getUserById(id);
        return new ResponseEntity<>(user, HttpStatus.OK);
    }

    // Update user profile
    // PUT /api/users/{id}
    @PutMapping("/{id}")
    public ResponseEntity<User> updateUser(@PathVariable int id,
                                            @Valid @RequestBody UserDTO userDTO) {
        User user = userService.updateUser(id, userDTO);
        return new ResponseEntity<>(user, HttpStatus.OK);
    }

    // Change password
    // PUT /api/users/{id}/change-password?oldPassword=xxx&newPassword=xxx
    @PutMapping("/{id}/change-password")
    public ResponseEntity<String> changePassword(@PathVariable int id,
                                                  @RequestParam String oldPassword,
                                                  @RequestParam String newPassword) {
        userService.changePassword(id, oldPassword, newPassword);
        return new ResponseEntity<>("Password changed successfully", HttpStatus.OK);
    }

    // Update profile picture
    // PUT /api/users/{id}/profile-picture?picturePath=xxx
    @PutMapping("/{id}/profile-picture")
    public ResponseEntity<String> updateProfilePicture(@PathVariable int id,
                                                         @RequestParam String picturePath) {
        userService.updateProfilePicture(id, picturePath);
        return new ResponseEntity<>("Profile picture updated successfully", HttpStatus.OK);
    }

}