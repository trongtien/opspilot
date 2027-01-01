package com.opspilot.modules.identity.models;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNull;

import java.time.Instant;

import org.junit.jupiter.api.Test;

class OrganizationMembershipTest {
    private static final Instant NOW = Instant.parse("2027-01-01T00:00:00Z");
    private static final Instant LATER = NOW.plusSeconds(60);

    @Test
    void createdMembershipIsJoinedImmediately() {
        var membership = OrganizationMembership.create(
            OrganizationMembershipId.generate(), OrganizationId.generate(),
            UserId.generate(), UserId.generate(), NOW);

        assertEquals(NOW, membership.getJoinedAt());
        assertNull(membership.getVersion());
    }

    @Test
    void invitedMembershipIsJoinedWhenActivated() {
        var membership = invite();
        assertNull(membership.getJoinedAt());

        membership.changeStatus(MembershipStatus.ACTIVE, LATER);

        assertEquals(LATER, membership.getJoinedAt());
    }

    @Test
    void reactivationKeepsOriginalJoinedAt() {
        var membership = invite();
        membership.changeStatus(MembershipStatus.ACTIVE, NOW);
        membership.changeStatus(MembershipStatus.SUSPENDED, LATER);
        membership.changeStatus(MembershipStatus.ACTIVE, LATER);

        assertEquals(NOW, membership.getJoinedAt());
    }

    @Test
    void restoresMembershipWithoutInvitationOrJoinDate() {
        var membership = OrganizationMembership.of(
            OrganizationMembershipId.generate(), OrganizationId.generate(),
            UserId.generate(), null, MembershipStatus.ACTIVE,
            null, null, NOW, NOW, 3L);

        assertNull(membership.getInvitedAt());
        assertNull(membership.getJoinedAt());
        assertEquals(3L, membership.getVersion());
    }

    private static OrganizationMembership invite() {
        return OrganizationMembership.invite(
            OrganizationMembershipId.generate(), OrganizationId.generate(),
            UserId.generate(), UserId.generate(), NOW);
    }
}
