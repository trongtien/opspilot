package com.opspilot.modules.identity.persistence.entities;

import java.time.Instant;
import java.util.UUID;

import com.opspilot.modules.identity.models.OrganizationStatus;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import jakarta.persistence.Version;

@Entity()
@Table(name = "organizations", schema = "identity")
public class OrganizationJpaEntity {
    @Id
    private UUID id;

    @Column(nullable = false, length = 100, unique = true)
    private String slug;

    @Column(nullable = false, length = 255)
    private String name;

    @Column(columnDefinition = "text")
    private String description;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false, length = 30)
    private OrganizationStatus status;

    @Column(name = "created_at", nullable = false)
    private Instant createdAt;

    @Column(name = "updated_at", nullable = false)
    private Instant updatedAt;

    @Column(name = "deleted_at")
    private Instant deletedAt;

    @Version
    private long version;

    protected OrganizationJpaEntity() {
    }

    public OrganizationJpaEntity(
        UUID id,
        String slug,
        String name,
        String description,
        OrganizationStatus status,
        Instant createdAt,
        Instant updatedAt,
        Instant deletedAt
    ) {
        this.id = id;
        this.slug = slug;
        this.name = name;
        this.description = description;
        this.status = status;
        this.createdAt = createdAt;
        this.updatedAt = updatedAt;
        this.deletedAt = deletedAt;
    }

    public UUID getId() {
        return id;
    }

    public String getSlug() {
        return slug;
    }

    public String getName() {
        return name;
    }

    public String getDescription() {
        return description;
    }

    public OrganizationStatus getStatus() {
        return status;
    }

    public Instant getCreatedAt() {
        return createdAt;
    }

    public Instant getUpdatedAt() {
        return updatedAt;
    }

    public Instant getDeletedAt() {
        return deletedAt;
    }

    public long getVersion() {
        return version;
    }


    public void updateFrom(
        String name,
        String description,
        OrganizationStatus status,
        Instant updatedAt,
        Instant deletedAt
    ) {
        this.name = name;
        this.description = description;
        this.status = status;
        this.updatedAt = updatedAt;
        this.deletedAt = deletedAt;
    }
}
