package com.enterprisegovernance.hub.repository;

import com.enterprisegovernance.hub.domain.AzureResource;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface AzureResourceRepository extends JpaRepository<AzureResource, Long> {
}