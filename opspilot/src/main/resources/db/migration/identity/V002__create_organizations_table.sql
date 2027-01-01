
CREATE TABLE identity.organizations
(
    id UUID PRIMARY KEY DEFAULT gen_random_uuid(),

    slug VARCHAR(100) NOT NULL,
    name VARCHAR(255) NOT NULL,
    description TEXT,

    status VARCHAR(30) NOT NULL DEFAULT 'ACTIVE',

    created_at TIMESTAMPTZ NOT NULL DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMPTZ NOT NULL DEFAULT CURRENT_TIMESTAMP,
    deleted_at TIMESTAMPTZ,

    version BIGINT NOT NULL DEFAULT 0,

    CONSTRAINT uq_organizations_slug
        UNIQUE (slug),

    CONSTRAINT ck_organizations_slug_format
        CHECK (slug ~ '^[a-z0-9]+(-[a-z0-9]+)*$'),

    CONSTRAINT ck_organizations_status
        CHECK (status IN ('ACTIVE', 'SUSPENDED', 'DELETED')),

    CONSTRAINT ck_organizations_version
        CHECK (version >= 0),

    CONSTRAINT ck_organizations_deleted_at
        CHECK (
            (status = 'DELETED' AND deleted_at IS NOT NULL)
            OR
            (status <> 'DELETED' AND deleted_at IS NULL)
        )
);

CREATE INDEX idx_organizations_status
    ON identity.organizations(status);

CREATE INDEX idx_organizations_created_at
    ON identity.organizations(created_at DESC);
