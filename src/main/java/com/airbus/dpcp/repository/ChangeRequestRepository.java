package com.airbus.dpcp.repository;

import com.airbus.dpcp.model.ChangeRequest;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ChangeRequestRepository extends JpaRepository<ChangeRequest, Long> {
    // That's it. Spring Boot now gives you save(), findAll(), deleteById(), etc.
}