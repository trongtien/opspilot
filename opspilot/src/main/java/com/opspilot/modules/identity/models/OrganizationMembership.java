package com.opspilot.modules.identity.models;

import java.time.Instant;
import java.util.Objects;
import java.util.UUID;

import com.opspilot.core.BusinessException;
import com.opspilot.core.ErrorCodeEnum;

import lombok.AllArgsConstructor;
import lombok.AccessLevel;
import lombok.Builder;
import lombok.Getter;

@Builder(access = AccessLevel.PRIVATE)
@Getter
@AllArgsConstructor(access = AccessLevel.PRIVATE)
public class OrganizationMembership {
    private final OrganizationMembershipId id;
    private final OrganizationId organizationId;
    private final UUID userId;
    private final UUID invitedByUserId;
    private MembershipStatus status;
    private final Instant invitedAt;
    private Instant joinedAt;
    private final Instant createdAt;
    private Instant updatedAt;

    public static OrganizationMembership of(
            OrganizationMembershipId id,
            OrganizationId organizationId,
            UUID userId,
            UUID invitedByUserId,
            MembershipStatus status,
            Instant invitedAt,
            Instant joinedAt,
            Instant createdAt,
            Instant updatedAt) {

        return OrganizationMembership.builder()
                .id(Objects.requireNonNull(id))
                .organizationId(Objects.requireNonNull(organizationId))
                .userId(Objects.requireNonNull(userId))
                .status(Objects.requireNonNull(status))
                .invitedByUserId(Objects.requireNonNull(invitedByUserId))
                .invitedAt(Objects.requireNonNull(invitedAt))
                .joinedAt(Objects.requireNonNull(joinedAt))
                .createdAt(Objects.requireNonNull(createdAt))
                .updatedAt(Objects.requireNonNull(updatedAt))
                .build();
    }

    public static OrganizationMembership invite(
            OrganizationMembershipId id,
            OrganizationId organizationId,
            UUID userId,
            UUID invitedByUserId,
            Instant now) {
        Objects.requireNonNull(id);
        Objects.requireNonNull(organizationId);
        Objects.requireNonNull(userId);
        Objects.requireNonNull(invitedByUserId);

        return OrganizationMembership.builder()
                .id(id)
                .organizationId(organizationId)
                .userId(userId)
                .status(MembershipStatus.INVITED)
                .invitedByUserId(invitedByUserId)
                .invitedAt(now)
                .joinedAt(null)
                .createdAt(now)
                .updatedAt(now)
                .build();

    }

    public static OrganizationMembership create(
            OrganizationMembershipId id,
            OrganizationId organizationId,
            UUID userId,
            UUID invitedByUserId,
            Instant now) {

        return OrganizationMembership.builder()
                .id(Objects.requireNonNull(id))
                .organizationId(Objects.requireNonNull(organizationId))
                .userId(Objects.requireNonNull(userId))
                .status(MembershipStatus.ACTIVE)
                .invitedByUserId(Objects.requireNonNull(invitedByUserId))
                .invitedAt(now)
                .joinedAt(null)
                .createdAt(now)
                .updatedAt(now)
                .build();

    }

    public void changeStatus(MembershipStatus s, Instant now) {
        Objects.requireNonNull(s, "Status cannot be null");
        Objects.requireNonNull(now, "Time cannot be null");

        if (this.status == s) {
            throw new BusinessException(ErrorCodeEnum.BAD_REQUEST,
                    "Organization is already" + s.getMembershipStatusName());
        }
        if (this.status != MembershipStatus.ACTIVE && s == MembershipStatus.SUSPENDED) {
            throw new BusinessException(ErrorCodeEnum.BAD_REQUEST,
                    "Only active membership can be suspended");
        }

        if (status != MembershipStatus.ACTIVE
                && status != MembershipStatus.SUSPENDED
                && s == MembershipStatus.LEFT) {
            throw new BusinessException(ErrorCodeEnum.BAD_REQUEST,
                    "Only active or suspended membership can leave");
        }

        this.status = s;
        this.updatedAt = now;
    }
}
