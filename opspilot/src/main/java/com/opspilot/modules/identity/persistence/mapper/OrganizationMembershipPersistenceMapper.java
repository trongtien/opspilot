package com.opspilot.modules.identity.persistence.mapper;

import com.opspilot.modules.identity.models.OrganizationId;
import com.opspilot.modules.identity.models.OrganizationMembership;
import com.opspilot.modules.identity.models.OrganizationMembershipId;
import com.opspilot.modules.identity.models.UserId;
import com.opspilot.modules.identity.persistence.entities.OrganizationMembershipJpaEntity;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.ReportingPolicy;

import java.util.UUID;

@Mapper(
        componentModel = "spring",
        unmappedTargetPolicy = ReportingPolicy.ERROR
)
public interface OrganizationMembershipPersistenceMapper {

    @Mapping(target = "id", expression = "java(membership.getId().value())")
    @Mapping(
            target = "organizationId",
            expression = "java(membership.getOrganizationId().value())"
    )
    @Mapping(
            target = "userId",
            expression = "java(membership.getUserId().value())"
    )
    @Mapping(
            target = "invitedByUserId",
            expression = """
                    java(membership.getInvitedByUserId() == null
                            ? null
                            : membership.getInvitedByUserId().value())
                    """
    )
    @Mapping(target = "status", source = "status")
    @Mapping(target = "invitedAt", source = "invitedAt")
    @Mapping(target = "joinedAt", source = "joinedAt")
    @Mapping(target = "createdAt", source = "createdAt")
    @Mapping(target = "updatedAt", source = "updatedAt")
    @Mapping(target = "version", source = "version")
    OrganizationMembershipJpaEntity toEntity(
            OrganizationMembership membership
    );

    default OrganizationMembership toDomain(
            OrganizationMembershipJpaEntity entity
    ) {
        if (entity == null) {
            return null;
        }

        UUID invitedByUserId = entity.getInvitedByUserId();
        return OrganizationMembership.of(
                OrganizationMembershipId.of(entity.getId()),
                OrganizationId.of(entity.getOrganizationId()),
                UserId.of(entity.getUserId()),
                invitedByUserId == null
                        ? null
                        : UserId.of(invitedByUserId),
                entity.getStatus(),
                entity.getInvitedAt(),
                entity.getJoinedAt(),
                entity.getCreatedAt(),
                entity.getUpdatedAt(),
                entity.getVersion()
        );
    }
}

