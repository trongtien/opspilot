package com.opspilot.modules.identity.persistence.mapper;

import org.springframework.stereotype.Component;

import com.opspilot.modules.identity.models.Organization;
import com.opspilot.modules.identity.models.OrganizationId;
import com.opspilot.modules.identity.models.OrganizationName;
import com.opspilot.modules.identity.models.OrganizationSlug;
import com.opspilot.modules.identity.persistence.entities.OrganizationJpaEntity;

@Component
public class OrganizationPersistenceMapper {
    public OrganizationJpaEntity toEntity(Organization organization) {
        return new OrganizationJpaEntity(
            organization.getId().value(),
            organization.getSlug().value(),
            organization.getName().value(),
            organization.getDescription(),
            organization.getStatus(),
            organization.getCreatedAt(),
            organization.getUpdatedAt(),
            organization.getDeletedAt()
        );
    }

    public Organization toDomain(OrganizationJpaEntity entity) {
        return Organization.of(
            OrganizationId.of(entity.getId()),
            OrganizationName.of(entity.getName()),
            OrganizationSlug.of(entity.getSlug()),
            entity.getDescription(),
            entity.getStatus(),
            entity.getCreatedAt(),
            entity.getUpdatedAt(),
            entity.getDeletedAt()
        );
    }
}
