package com.opspilot.modules.identity.persistence.springjpa;

import java.util.Optional;
import java.util.UUID;

import org.springframework.data.jpa.repository.JpaRepository;

import com.opspilot.modules.identity.persistence.entities.OrganizationJpaEntity;

public interface SpringJpaOrganizationRepository  extends JpaRepository<OrganizationJpaEntity, UUID> {
    boolean existsBySlug(String slug);
    Optional<OrganizationJpaEntity> findBySlug(String slug);
    Optional<OrganizationJpaEntity> findByIdAndSlug(UUID id, String slug);
}
