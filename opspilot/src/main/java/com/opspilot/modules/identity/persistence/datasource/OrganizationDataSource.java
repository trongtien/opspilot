package com.opspilot.modules.identity.persistence.datasource;

import java.util.Optional;

import org.springframework.stereotype.Repository;

import com.opspilot.modules.identity.models.Organization;
import com.opspilot.modules.identity.models.OrganizationId;
import com.opspilot.modules.identity.models.OrganizationSlug;
import com.opspilot.modules.identity.persistence.mapper.OrganizationPersistenceMapper;
import com.opspilot.modules.identity.persistence.springjpa.SpringJpaOrganizationRepository;
import com.opspilot.modules.identity.port.OrganizationRepository;

@Repository
public class OrganizationDataSource implements OrganizationRepository{
    private final OrganizationPersistenceMapper organizationPersistenceMapper;
    private final SpringJpaOrganizationRepository springJpaOrganizationRepository;

    public OrganizationDataSource(
        SpringJpaOrganizationRepository springJpaOrganizationRepository,
        OrganizationPersistenceMapper organizationPersistenceMapper
    ) {
        this.springJpaOrganizationRepository = springJpaOrganizationRepository;
        this.organizationPersistenceMapper = organizationPersistenceMapper;
    }

    @Override
	public Organization save(Organization organization) {
        var entity = organizationPersistenceMapper.toEntity(organization);
        entity = springJpaOrganizationRepository.save(entity);

        return organizationPersistenceMapper.toDomain(entity);
	}

    @Override
	public Optional<Organization> findById(OrganizationId id) {
        return springJpaOrganizationRepository.findById(id.value())
            .map(organizationPersistenceMapper::toDomain);
	}	

	@Override
	public boolean existsBySlug(OrganizationSlug slug) {
		return springJpaOrganizationRepository.existsBySlug(slug.value());
	}

	@Override
	public Optional<Organization> findBySlug(OrganizationSlug slug) {
	    return springJpaOrganizationRepository.findBySlug(slug.value())
            .map(organizationPersistenceMapper::toDomain);
	}

	@Override
	public Optional<Organization> findByIdAndSlug(OrganizationId id, OrganizationSlug slug) {
		return springJpaOrganizationRepository.findByIdAndSlug(id.value(), slug.value())
            .map(organizationPersistenceMapper::toDomain);
	}

    @Override
    public int update(OrganizationId id, Organization organization) {
        var entity = organizationPersistenceMapper.toEntity(organization);
        return springJpaOrganizationRepository.updateById(
            id.value(),
            entity
        );
    }

    @Override
    public boolean existsById(OrganizationId id) {
        return springJpaOrganizationRepository.existsById(
            id.value()
        );
    }
}
