
CREATE TABLE identity.organization_memberships
(
    id UUID PRIMARY KEY DEFAULT gen_random_uuid(),

    organization_id UUID NOT NULL,
    user_id UUID NOT NULL,

    status VARCHAR(30) NOT NULL DEFAULT 'ACTIVE',

    joined_at TIMESTAMPTZ,
    invited_at TIMESTAMPTZ,
    invited_by_user_id UUID,

    created_at TIMESTAMPTZ NOT NULL DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMPTZ NOT NULL DEFAULT CURRENT_TIMESTAMP,

    version BIGINT NOT NULL DEFAULT 0,

    CONSTRAINT fk_memberships_organization
        FOREIGN KEY (organization_id)
        REFERENCES identity.organizations(id),

    CONSTRAINT fk_memberships_user
        FOREIGN KEY (user_id)
        REFERENCES identity.users(id),

    CONSTRAINT fk_memberships_invited_by
        FOREIGN KEY (invited_by_user_id)
        REFERENCES identity.users(id),

    CONSTRAINT uq_organization_memberships
        UNIQUE (organization_id, user_id),

    CONSTRAINT ck_memberships_status
        CHECK (
            status IN (
                'INVITED',
                'ACTIVE',
                'SUSPENDED',
                'LEFT'
            )
        ),

    CONSTRAINT ck_memberships_version
        CHECK (version >= 0)
);

CREATE INDEX idx_memberships_user_id
    ON identity.organization_memberships(user_id);

CREATE INDEX idx_memberships_organization_status
    ON identity.organization_memberships(
        organization_id,
        status
    );

CREATE INDEX idx_memberships_invited_by
    ON identity.organization_memberships(invited_by_user_id)
    WHERE invited_by_user_id IS NOT NULL;
