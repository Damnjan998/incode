package com.damnjan.incode.repository;

import com.damnjan.incode.entity.VerificationEntity;
import java.util.Optional;
import java.util.UUID;
import org.springframework.data.jpa.repository.JpaRepository;

public interface VerificationRepository extends JpaRepository<VerificationEntity, Long> {

  Optional<VerificationEntity> findByVerificationId(UUID verificationId);
}
