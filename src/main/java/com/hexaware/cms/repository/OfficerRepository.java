package com.hexaware.cms.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import com.hexaware.cms.model.Officer;

@Repository
public interface OfficerRepository extends JpaRepository<Officer, Integer> {

    // Find officer by user id — used to get officer profile
    Optional<Officer> findByUserId(int userId);

    // Check if badge number already exists
    boolean existsByBadgeNumber(String badgeNumber);

    // Get all officers sorted by active case count (ascending)
    // Used by Station Head to assign officer with least cases
    List<Officer> findAllByOrderByActiveCaseCountAsc();

    // Get officer with least active cases — for smart assignment
    @Query("SELECT o FROM Officer o ORDER BY o.activeCaseCount ASC LIMIT 1")
    Optional<Officer> findOfficerWithLeastCases();

}