package com.hexaware.cms.service;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;

import java.time.LocalDate;
import java.util.Optional;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;

import com.hexaware.cms.dto.UserDTO;
import com.hexaware.cms.model.User;
import com.hexaware.cms.model.User.Role;
import com.hexaware.cms.repository.UserRepository;

public class UserServiceTest {

    @Mock
    private UserRepository userRepository;

    @InjectMocks
    private UserServiceImpl userService;

    private User mockUser;
    private UserDTO mockUserDTO;

    // Runs before every test — sets up test data
    @BeforeEach
    public void setUp() {
        MockitoAnnotations.openMocks(this);

        mockUser = new User();
        mockUser.setId(1);
        mockUser.setName("John Doe");
        mockUser.setEmail("john@example.com");
        mockUser.setPassword("Password@1");
        mockUser.setPhone("9876543210");
        mockUser.setAddress("Chennai");
        mockUser.setDob(LocalDate.of(1995, 5, 15));
        mockUser.setAadhaarNumber("123456789012");
        mockUser.setPanNumber("ABCDE1234F");
        mockUser.setRole(Role.CITIZEN);

        mockUserDTO = new UserDTO();
        mockUserDTO.setName("John Doe");
        mockUserDTO.setEmail("john@example.com");
        mockUserDTO.setPassword("Password@1");
        mockUserDTO.setPhone("9876543210");
        mockUserDTO.setAddress("Chennai");
        mockUserDTO.setDob(LocalDate.of(1995, 5, 15));
        mockUserDTO.setAadhaarNumber("123456789012");
        mockUserDTO.setPanNumber("ABCDE1234F");
        mockUserDTO.setRole("CITIZEN");
    }

    // Test 1: Register user successfully
    @Test
    public void testRegisterUser_Success() {
        when(userRepository.existsByEmail(mockUserDTO.getEmail())).thenReturn(false);
        when(userRepository.existsByAadhaarNumber(mockUserDTO.getAadhaarNumber())).thenReturn(false);
        when(userRepository.existsByPanNumber(mockUserDTO.getPanNumber())).thenReturn(false);
        when(userRepository.save(any(User.class))).thenReturn(mockUser);

        User result = userService.registerUser(mockUserDTO);

        assertNotNull(result);
        assertEquals("John Doe", result.getName());
        assertEquals("john@example.com", result.getEmail());
    }

    // Test 2: Register user with duplicate email
    @Test
    public void testRegisterUser_DuplicateEmail() {
        when(userRepository.existsByEmail(mockUserDTO.getEmail())).thenReturn(true);

        assertThrows(RuntimeException.class, () -> {
            userService.registerUser(mockUserDTO);
        });
    }

    // Test 3: Register user with duplicate Aadhaar
    @Test
    public void testRegisterUser_DuplicateAadhaar() {
        when(userRepository.existsByEmail(mockUserDTO.getEmail())).thenReturn(false);
        when(userRepository.existsByAadhaarNumber(mockUserDTO.getAadhaarNumber())).thenReturn(true);

        assertThrows(RuntimeException.class, () -> {
            userService.registerUser(mockUserDTO);
        });
    }

    // Test 4: Login successfully
    @Test
    public void testLoginUser_Success() {
        when(userRepository.findByEmail("john@example.com")).thenReturn(Optional.of(mockUser));

        User result = userService.loginUser("john@example.com", "Password@1");

        assertNotNull(result);
        assertEquals("john@example.com", result.getEmail());
    }

    // Test 5: Login with wrong email
    @Test
    public void testLoginUser_UserNotFound() {
        when(userRepository.findByEmail("wrong@example.com")).thenReturn(Optional.empty());

        assertThrows(RuntimeException.class, () -> {
            userService.loginUser("wrong@example.com", "Password@1");
        });
    }

    // Test 6: Login with wrong password
    @Test
    public void testLoginUser_WrongPassword() {
        when(userRepository.findByEmail("john@example.com")).thenReturn(Optional.of(mockUser));

        assertThrows(RuntimeException.class, () -> {
            userService.loginUser("john@example.com", "WrongPassword");
        });
    }

    // Test 7: Get user by id successfully
    @Test
    public void testGetUserById_Success() {
        when(userRepository.findById(1)).thenReturn(Optional.of(mockUser));

        User result = userService.getUserById(1);

        assertNotNull(result);
        assertEquals(1, result.getId());
    }

    // Test 8: Get user by id not found
    @Test
    public void testGetUserById_NotFound() {
        when(userRepository.findById(99)).thenReturn(Optional.empty());

        assertThrows(RuntimeException.class, () -> {
            userService.getUserById(99);
        });
    }

    // Test 9: Change password successfully
    @Test
    public void testChangePassword_Success() {
        when(userRepository.findById(1)).thenReturn(Optional.of(mockUser));
        when(userRepository.save(any(User.class))).thenReturn(mockUser);

        boolean result = userService.changePassword(1, "Password@1", "NewPass@1");

        assertTrue(result);
    }

    // Test 10: Change password with wrong old password
    @Test
    public void testChangePassword_WrongOldPassword() {
        when(userRepository.findById(1)).thenReturn(Optional.of(mockUser));

        assertThrows(RuntimeException.class, () -> {
            userService.changePassword(1, "WrongOld@1", "NewPass@1");
        });
    }

}