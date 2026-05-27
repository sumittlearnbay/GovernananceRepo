package com.enterprisegovernance.hub.repository;

import com.enterprisegovernance.hub.domain.GovernanceFinding;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface GovernanceFindingRepository extends JpaRepository<GovernanceFinding, Long> {
}