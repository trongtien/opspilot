package com.opspilot.modules.identity.port;

import java.util.Optional;

import com.opspilot.modules.identity.models.Organization;
import com.opspilot.modules.identity.models.OrganizationId;
import com.opspilot.modules.identity.models.OrganizationSlug;

public interface OrganizationRepository {
    boolean existsBySlug(OrganizationSlug slug);
    boolean existsById(OrganizationId id);
    Optional<Organization> findById(OrganizationId id);
    Optional<Organization> findBySlug(OrganizationSlug slug);
    Organization save(Organization organization);
    int update(OrganizationId id, Organization organization);
    Optional<Organization> findByIdAndSlug(OrganizationId id, OrganizationSlug slug);
}
