package com.testingautomation.testingautomationplatform.repository;

import com.testingautomation.testingautomationplatform.model.Chain;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.UUID;

@Repository
public interface ChainRepository extends JpaRepository<Chain, UUID> {
}
