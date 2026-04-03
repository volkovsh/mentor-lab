package com.mentorlab.api.repo;

import com.mentorlab.api.domain.LabUser;
import java.util.Optional;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;

public interface LabUserRepository extends JpaRepository<LabUser, Long>, JpaSpecificationExecutor<LabUser> {

    Optional<LabUser> findByEmailIgnoreCase(String email);
}
