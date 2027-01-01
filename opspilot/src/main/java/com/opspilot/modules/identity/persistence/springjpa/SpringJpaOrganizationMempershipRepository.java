package com.opspilot.modules.identity.persistence.springjpa;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

import org.springframework.data.jpa.repository.JpaRepository;

import com.opspilot.modules.identity.persistence.entities.OrganizationMembershipJpaEntity;

public interface SpringJpaOrganizationMempershipRepository
        extends JpaRepository<OrganizationMembershipJpaEntity, UUID> {

    Optional<OrganizationMembershipJpaEntity> findByOrganizationIdAndUserId(
            UUID organizationId,
            UUID userId);

    boolean existsByOrganizationIdAndUserId(
            UUID organizationId,
            UUID userId);

    List<OrganizationMembershipJpaEntity> findAllByOrganizationIdOrderByCreatedAtDesc(
            UUID organizationId);
}
