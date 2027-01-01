package com.opspilot.modules.identity.persistence;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.time.Instant;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.dao.OptimisticLockingFailureException;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.test.context.DynamicPropertyRegistry;
import org.springframework.test.context.DynamicPropertySource;
import org.testcontainers.junit.jupiter.Container;
import org.testcontainers.junit.jupiter.Testcontainers;
import org.testcontainers.postgresql.PostgreSQLContainer;

import com.opspilot.modules.identity.models.MembershipStatus;
import com.opspilot.modules.identity.models.OrganizationId;
import com.opspilot.modules.identity.models.OrganizationMembership;
import com.opspilot.modules.identity.models.OrganizationMembershipId;
import com.opspilot.modules.identity.models.UserId;
import com.opspilot.modules.identity.port.OrganizationMembershipRepository;

/** Requires Docker. Run with: mvn test -Dtest=OrganizationMembershipPersistenceIT */
@Testcontainers
@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.NONE)
class OrganizationMembershipPersistenceIT {
    private static final Instant NOW = Instant.parse("2027-01-01T00:00:00Z");

    @Container
    static final PostgreSQLContainer POSTGRES = new PostgreSQLContainer("postgres:18-alpine");

    @DynamicPropertySource
    static void datasource(DynamicPropertyRegistry registry) {
        registry.add("spring.datasource.url", POSTGRES::getJdbcUrl);
        registry.add("spring.datasource.username", POSTGRES::getUsername);
        registry.add("spring.datasource.password", POSTGRES::getPassword);
    }

    @Autowired
    private OrganizationMembershipRepository repository;

    @Autowired
    private JdbcTemplate jdbc;

    @Test
    void savesAndFindsMembership() {
        var saved = repository.save(invite());

        assertEquals(0L, saved.getVersion());
        assertNull(saved.getJoinedAt());
        assertTrue(repository.findById(saved.getId()).isPresent());
        assertEquals(saved.getId(), repository
            .findByOrganizationAndUser(saved.getOrganizationId(), saved.getUserId())
            .orElseThrow().getId());
        assertTrue(repository.existsByOrganizationAndUser(saved.getOrganizationId(), saved.getUserId()));
        assertFalse(repository.existsByOrganizationAndUser(saved.getOrganizationId(), UserId.generate()));
        assertEquals(1, repository.findAllByOrganizationId(saved.getOrganizationId()).size());
        assertTrue(repository.findAllByOrganizationId(OrganizationId.generate()).isEmpty());
    }

    @Test
    void rejectsUpdateFromStaleVersion() {
        var id = repository.save(invite()).getId();
        var first = repository.findById(id).orElseThrow();
        var stale = repository.findById(id).orElseThrow();

        first.changeStatus(MembershipStatus.ACTIVE, NOW);
        var updated = repository.save(first);
        assertEquals(1L, updated.getVersion());
        assertEquals(NOW, updated.getJoinedAt());

        stale.changeStatus(MembershipStatus.ACTIVE, NOW.plusSeconds(60));
        assertThrows(OptimisticLockingFailureException.class, () -> repository.save(stale));
    }

    private OrganizationMembership invite() {
        var organizationId = OrganizationId.generate();
        var userId = UserId.generate();
        jdbc.update("INSERT INTO identity.organizations (id, slug, name) VALUES (?, ?, 'Org')",
            organizationId.value(), "org-" + organizationId.value());
        jdbc.update("INSERT INTO identity.users (id, full_name) VALUES (?, 'User')", userId.value());
        return OrganizationMembership.invite(
            OrganizationMembershipId.generate(), organizationId, userId, userId, NOW);
    }
}
