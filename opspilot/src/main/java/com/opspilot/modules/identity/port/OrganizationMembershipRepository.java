package com.opspilot.modules.identity.port;

import java.util.List;
import java.util.Optional;

import com.opspilot.modules.identity.models.OrganizationId;
import com.opspilot.modules.identity.models.OrganizationMembership;
import com.opspilot.modules.identity.models.OrganizationMembershipId;
import com.opspilot.modules.identity.models.UserId;

public interface OrganizationMembershipRepository {
    OrganizationMembership save(OrganizationMembership membership);

    Optional<OrganizationMembership> findById(
            OrganizationMembershipId id);

    Optional<OrganizationMembership> findByOrganizationAndUser(
            OrganizationId organizationId,
            UserId userId);

    boolean existsByOrganizationAndUser(
            OrganizationId organizationId,
            UserId userId);

    List<OrganizationMembership> findAllByOrganizationId(
            OrganizationId organizationId);
}
