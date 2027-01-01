package com.opspilot.modules.identity.models;

import java.time.Instant;
import java.util.Objects;

import com.opspilot.core.BusinessException;
import com.opspilot.core.ErrorCodeEnum;
import com.opspilot.core.StringTransform;

import lombok.AccessLevel;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;


@Builder(access = AccessLevel.PRIVATE)
@Getter
@AllArgsConstructor(access = AccessLevel.PRIVATE)
public class Organization {
    private final OrganizationId id;
    private OrganizationName name;
    private final OrganizationSlug slug;
    private String description;
    private OrganizationStatus status;
    private final Instant createdAt;
    private Instant updatedAt;
    private Instant deletedAt;

    public static Organization of(
            OrganizationId id,
            OrganizationName name,
            OrganizationSlug slug,
            String description,
            OrganizationStatus status,
            Instant createdAt,
            Instant updatedAt,
            Instant deletedAt) {
        var org = new Organization(
                Objects.requireNonNull(id),
                Objects.requireNonNull(name),
                Objects.requireNonNull(slug),
                StringTransform.toNullString(description),
                Objects.requireNonNull(status),
                Objects.requireNonNull(createdAt),
                Objects.requireNonNull(updatedAt),
                deletedAt);
        return org;
    }

    public static Organization create(
        OrganizationId id,
        OrganizationName name,
        OrganizationSlug slug,
        String description,
        Instant now
    ) {
        return new Organization(
                id,
                name,
                slug,
                StringTransform.toNullString(description),
                OrganizationStatus.ACTIVE,
                now,
                now,
                null
        );
    }

    public void update(
        OrganizationName name,
        String description,
        Instant now
    ) {
        assertNotDeleted();
        this.name = Objects.requireNonNull(name);
        this.description = StringTransform.toNullString(description);
        this.updatedAt = Objects.requireNonNull(now);
    }

    public void changeStatus(OrganizationStatus s) {
        assertNotDeleted();
        
        if(this.status == s) {
            throw new BusinessException(
                ErrorCodeEnum.BAD_REQUEST, 
                "Organization is already" + s.getStatus()
            );
        }

        var now = Instant.now();
        this.status = s;  
        this.updatedAt = now;
        if(s == OrganizationStatus.DELETED) {
            this.deletedAt = now;
            this.validateState();
        }
    }

    private void validateState() {
        if (status == OrganizationStatus.DELETED && deletedAt == null) {
            throw new BusinessException(
                ErrorCodeEnum.INTERNAL, 
                "Deleted organization must have deletedAt"
            );
        }

        if (status != OrganizationStatus.DELETED && deletedAt != null) {
            throw new BusinessException(
                ErrorCodeEnum.INTERNAL, 
                "Non-deleted organization cannot have deletedAt"
            );
        }
    }

    private void assertNotDeleted() {
        if(deletedAt != null && status == OrganizationStatus.DELETED) {
            throw new BusinessException(
                ErrorCodeEnum.BAD_REQUEST, 
                "Deleted organization cannot be modified"
            );
        }
    }
}
