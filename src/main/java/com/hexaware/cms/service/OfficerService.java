package com.hexaware.cms.service;

import java.util.List;

import com.hexaware.cms.dto.OfficerDTO;
import com.hexaware.cms.model.Officer;

public interface OfficerService {

    Officer addOfficer(OfficerDTO officerDTO);

    boolean removeOfficer(int officerId);

    List<Officer> getAllOfficers();

    Officer getOfficerById(int officerId);

    Officer getOfficerWithLeastCases();

}