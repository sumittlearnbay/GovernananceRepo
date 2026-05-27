package com.enterprisegovernance.hub.repository;

import com.enterprisegovernance.hub.domain.ADUser;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ADUserRepository extends JpaRepository<ADUser, Long> {
}