
CREATE TABLE identity.users
(
    id UUID PRIMARY KEY DEFAULT gen_random_uuid(),

    email VARCHAR(320),
    full_name VARCHAR(255) NOT NULL,
    display_name VARCHAR(150),
    avatar_url TEXT,

    status VARCHAR(30) NOT NULL DEFAULT 'ACTIVE',

    email_verified_at TIMESTAMPTZ,
    last_authenticated_at TIMESTAMPTZ,

    created_at TIMESTAMPTZ NOT NULL DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMPTZ NOT NULL DEFAULT CURRENT_TIMESTAMP,
    deleted_at TIMESTAMPTZ,

    version BIGINT NOT NULL DEFAULT 0,

    CONSTRAINT ck_users_status
        CHECK (status IN ('ACTIVE', 'INACTIVE', 'BLOCKED', 'DELETED')),

    CONSTRAINT ck_users_version
        CHECK (version >= 0),

    CONSTRAINT ck_users_deleted_at
        CHECK (
            (status = 'DELETED' AND deleted_at IS NOT NULL)
            OR
            (status <> 'DELETED' AND deleted_at IS NULL)
        )
);

CREATE UNIQUE INDEX uq_users_email
    ON identity.users (LOWER(email))
    WHERE email IS NOT NULL AND deleted_at IS NULL;

CREATE INDEX idx_users_status
    ON identity.users(status);

CREATE INDEX idx_users_created_at
    ON identity.users(created_at DESC);
