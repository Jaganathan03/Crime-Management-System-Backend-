package com.hexaware.cms.service;

import com.hexaware.cms.dto.UserDTO;
import com.hexaware.cms.model.User;

public interface UserService {

    User registerUser(UserDTO userDTO);

    User loginUser(String email, String password);

    User getUserById(int id);

    User updateUser(int id, UserDTO userDTO);

    boolean changePassword(int userId, String oldPassword, String newPassword);

    boolean updateProfilePicture(int userId, String picturePath);

}