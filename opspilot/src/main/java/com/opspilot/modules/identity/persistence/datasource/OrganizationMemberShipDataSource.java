package com.opspilot.modules.identity.persistence.datasource;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Repository;

import com.opspilot.modules.identity.models.OrganizationId;
import com.opspilot.modules.identity.models.OrganizationMembership;
import com.opspilot.modules.identity.models.OrganizationMembershipId;
import com.opspilot.modules.identity.models.UserId;
import com.opspilot.modules.identity.persistence.mapper.OrganizationMembershipPersistenceMapper;
import com.opspilot.modules.identity.persistence.springjpa.SpringJpaOrganizationMempershipRepository;
import com.opspilot.modules.identity.port.OrganizationMembershipRepository;

@Repository
public class OrganizationMemberShipDataSource implements OrganizationMembershipRepository{
    private final OrganizationMembershipPersistenceMapper mapper;
    private final SpringJpaOrganizationMempershipRepository jpa;

    public OrganizationMemberShipDataSource(
        SpringJpaOrganizationMempershipRepository springJpaOrganizationMempershipRepository,
        OrganizationMembershipPersistenceMapper organizationMembershipPersistenceMapper
    ) {
        this.jpa = springJpaOrganizationMempershipRepository;
        this.mapper = organizationMembershipPersistenceMapper;
    }

    @Override
    public OrganizationMembership save(OrganizationMembership membership) {
        var entity = mapper.toEntity(membership);
        return mapper.toDomain(jpa.saveAndFlush(entity));
    }

    @Override
    public Optional<OrganizationMembership> findById(OrganizationMembershipId id) {
        return jpa.findById(id.value())
            .map(mapper::toDomain);
    }

    @Override
    public Optional<OrganizationMembership> findByOrganizationAndUser(OrganizationId organizationId, UserId userId) {
        return jpa.findByOrganizationIdAndUserId(organizationId.value(), userId.value())
            .map(mapper::toDomain);
    }

    @Override
    public boolean existsByOrganizationAndUser(OrganizationId organizationId, UserId userId) {
        return jpa.existsByOrganizationIdAndUserId(organizationId.value(), userId.value());
    }

    @Override
    public List<OrganizationMembership> findAllByOrganizationId(OrganizationId organizationId) {
        return jpa.findAllByOrganizationIdOrderByCreatedAtDesc(organizationId.value())
            .stream()
            .map(mapper::toDomain)
            .toList();
    }

}
