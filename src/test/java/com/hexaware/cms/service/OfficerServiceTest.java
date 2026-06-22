package com.hexaware.cms.service;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;

import java.util.Arrays;
import java.util.List;
import java.util.Optional;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;

import com.hexaware.cms.dto.OfficerDTO;
import com.hexaware.cms.model.Officer;
import com.hexaware.cms.model.User;
import com.hexaware.cms.model.User.Role;
import com.hexaware.cms.repository.OfficerRepository;
import com.hexaware.cms.repository.UserRepository;

public class OfficerServiceTest {

    @Mock
    private OfficerRepository officerRepository;

    @Mock
    private UserRepository userRepository;

    @InjectMocks
    private OfficerServiceImpl officerService;

    private Officer mockOfficer;
    private User mockUser;
    private OfficerDTO mockOfficerDTO;

    @BeforeEach
    public void setUp() {
        MockitoAnnotations.openMocks(this);

        mockUser = new User();
        mockUser.setId(1);
        mockUser.setName("Officer Ram");
        mockUser.setEmail("ram@cms.gov.in");
        mockUser.setRole(Role.OFFICER);

        mockOfficer = new Officer();
        mockOfficer.setId(1);
        mockOfficer.setUser(mockUser);
        mockOfficer.setBadgeNumber("BDG001");
        mockOfficer.setDepartment("Crime Branch");
        mockOfficer.setActiveCaseCount(0);

        mockOfficerDTO = new OfficerDTO();
        mockOfficerDTO.setUserId(1);
        mockOfficerDTO.setBadgeNumber("BDG001");
        mockOfficerDTO.setDepartment("Crime Branch");
    }

    // Test 1: Add officer successfully
    @Test
    public void testAddOfficer_Success() {
        when(officerRepository.existsByBadgeNumber("BDG001")).thenReturn(false);
        when(userRepository.findById(1)).thenReturn(Optional.of(mockUser));
        when(officerRepository.save(any(Officer.class))).thenReturn(mockOfficer);

        Officer result = officerService.addOfficer(mockOfficerDTO);

        assertNotNull(result);
        assertEquals("BDG001", result.getBadgeNumber());
    }

    // Test 2: Add officer with duplicate badge number
    @Test
    public void testAddOfficer_DuplicateBadge() {
        when(officerRepository.existsByBadgeNumber("BDG001")).thenReturn(true);

        assertThrows(RuntimeException.class, () -> {
            officerService.addOfficer(mockOfficerDTO);
        });
    }

    // Test 3: Remove officer with no active cases
    @Test
    public void testRemoveOfficer_Success() {
        when(officerRepository.findById(1)).thenReturn(Optional.of(mockOfficer));

        boolean result = officerService.removeOfficer(1);

        assertTrue(result);
    }

    // Test 4: Remove officer with active cases
    @Test
    public void testRemoveOfficer_HasActiveCases() {
        mockOfficer.setActiveCaseCount(3);
        when(officerRepository.findById(1)).thenReturn(Optional.of(mockOfficer));

        assertThrows(RuntimeException.class, () -> {
            officerService.removeOfficer(1);
        });
    }

    // Test 5: Get all officers
    @Test
    public void testGetAllOfficers_Success() {
        when(officerRepository.findAllByOrderByActiveCaseCountAsc())
                .thenReturn(Arrays.asList(mockOfficer));

        List<Officer> result = officerService.getAllOfficers();

        assertNotNull(result);
        assertEquals(1, result.size());
    }

    // Test 6: Get officer by id successfully
    @Test
    public void testGetOfficerById_Success() {
        when(officerRepository.findById(1)).thenReturn(Optional.of(mockOfficer));

        Officer result = officerService.getOfficerById(1);

        assertNotNull(result);
        assertEquals(1, result.getId());
    }

    // Test 7: Get officer by id not found
    @Test
    public void testGetOfficerById_NotFound() {
        when(officerRepository.findById(99)).thenReturn(Optional.empty());

        assertThrows(RuntimeException.class, () -> {
            officerService.getOfficerById(99);
        });
    }

    // Test 8: Get officer with least cases
    @Test
    public void testGetOfficerWithLeastCases_Success() {
        when(officerRepository.findOfficerWithLeastCases()).thenReturn(Optional.of(mockOfficer));

        Officer result = officerService.getOfficerWithLeastCases();

        assertNotNull(result);
        assertEquals(0, result.getActiveCaseCount());
    }

}