package com.hexaware.cms.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.hexaware.cms.dto.OfficerDTO;
import com.hexaware.cms.exception.DuplicateResourceException;
import com.hexaware.cms.exception.InvalidStatusTransitionException;
import com.hexaware.cms.exception.ResourceNotFoundException;
import com.hexaware.cms.model.Officer;
import com.hexaware.cms.model.User;
import com.hexaware.cms.repository.OfficerRepository;
import com.hexaware.cms.repository.UserRepository;

@Service
public class OfficerServiceImpl implements OfficerService {

    @Autowired
    private OfficerRepository officerRepository;

    @Autowired
    private UserRepository userRepository;

    @Override
    public Officer addOfficer(OfficerDTO officerDTO) {
        // Check if badge number already exists
        if (officerRepository.existsByBadgeNumber(officerDTO.getBadgeNumber())) {
            throw new DuplicateResourceException("Badge number already exists: " + officerDTO.getBadgeNumber());
        }

        // Fetch user by userId
        User user = userRepository.findById(officerDTO.getUserId())
                .orElseThrow(() -> new ResourceNotFoundException("User not found with id: " + officerDTO.getUserId()));

        // Map DTO to Entity
        Officer officer = new Officer();
        officer.setUser(user);
        officer.setBadgeNumber(officerDTO.getBadgeNumber());
        officer.setDepartment(officerDTO.getDepartment());
        officer.setActiveCaseCount(0);

        return officerRepository.save(officer);
    }

    @Override
    public boolean removeOfficer(int officerId) {
        Officer officer = officerRepository.findById(officerId)
                .orElseThrow(() -> new ResourceNotFoundException("Officer not found with id: " + officerId));

        // Do not remove if officer has active cases
        if (officer.getActiveCaseCount() > 0) {
            throw new InvalidStatusTransitionException("Cannot remove officer with active cases");
        }

        officerRepository.deleteById(officerId);
        return true;
    }

    @Override
    public List<Officer> getAllOfficers() {
        return officerRepository.findAllByOrderByActiveCaseCountAsc();
    }

    @Override
    public Officer getOfficerById(int officerId) {
        return officerRepository.findById(officerId)
                .orElseThrow(() -> new ResourceNotFoundException("Officer not found with id: " + officerId));
    }

    @Override
    public Officer getOfficerWithLeastCases() {
        return officerRepository.findOfficerWithLeastCases()
                .orElseThrow(() -> new ResourceNotFoundException("No officers available"));
    }

}