package com.opspilot.modules.identity.persistence.springjpa;

import java.util.Optional;
import java.util.UUID;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import com.opspilot.modules.identity.persistence.entities.OrganizationJpaEntity;

public interface SpringJpaOrganizationRepository  extends JpaRepository<OrganizationJpaEntity, UUID> {
    boolean existsBySlug(String slug);
    Optional<OrganizationJpaEntity> findBySlug(String slug);
    Optional<OrganizationJpaEntity> findByIdAndSlug(UUID id, String slug);

    @Modifying(flushAutomatically = true, clearAutomatically = true)
    @Query("""
        UPDATE OrganizationJpaEntity o
        SET o.name        = COALESCE(:#{#entity.name}, o.name),
            o.description = :#{#entity.description},
            o.status      = COALESCE(:#{#entity.status}, o.status),
            o.updatedAt   = COALESCE(:#{#entity.updatedAt}, o.updatedAt),
            o.deletedAt   = COALESCE(:#{#entity.deletedAt}, o.deletedAt),
            o.version     = o.version + 1
        WHERE o.id = :id
    """)
    int updateById(@Param("id") UUID id, @Param("entity") OrganizationJpaEntity entity);
}
