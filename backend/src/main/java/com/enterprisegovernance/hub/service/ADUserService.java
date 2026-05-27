package com.enterprisegovernance.hub.service;

import com.enterprisegovernance.hub.domain.ADUser;
import com.enterprisegovernance.hub.repository.ADUserRepository;
import jakarta.annotation.PostConstruct;
import org.springframework.stereotype.Service;

import java.util.Date;
import java.util.List;

@Service
public class ADUserService {

    private final ADUserRepository adUserRepository;

    public ADUserService(ADUserRepository adUserRepository) {
        this.adUserRepository = adUserRepository;
    }

    public List<ADUser> getAllADUsers() {
        return adUserRepository.findAll();
    }

    @PostConstruct
    public void loadMockData() {
        if (adUserRepository.count() == 0) {
            ADUser user1 = new ADUser();
            user1.setUsername("john.doe");
            user1.setGroupMembership("Domain Users, Finance");
            user1.setLastLogin(new Date());
            user1.setDisabled(false);
            adUserRepository.save(user1);

            ADUser user2 = new ADUser();
            user2.setUsername("jane.smith");
            user2.setGroupMembership("Domain Admins, IT");
            user2.setLastLogin(new Date());
            user2.setDisabled(false);
            adUserRepository.save(user2);

            ADUser user3 = new ADUser();
            user3.setUsername("old.user");
            user3.setGroupMembership("Domain Users");
            user3.setLastLogin(new Date(System.currentTimeMillis() - 1000L * 60 * 60 * 24 * 90)); // 90 days ago
            user3.setDisabled(true);
            adUserRepository.save(user3);
        }
    }
}