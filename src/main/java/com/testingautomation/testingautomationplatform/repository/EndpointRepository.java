package com.testingautomation.testingautomationplatform.repository;

import com.testingautomation.testingautomationplatform.model.Endpoint;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.UUID;

@Repository
public interface EndpointRepository extends JpaRepository<Endpoint, UUID> {
}
