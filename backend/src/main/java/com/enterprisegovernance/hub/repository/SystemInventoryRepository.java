package com.enterprisegovernance.hub.repository;

import com.enterprisegovernance.hub.domain.SystemInventory;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface SystemInventoryRepository extends JpaRepository<SystemInventory, Long> {
}