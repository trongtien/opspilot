
CREATE TABLE identity.external_identities
(
    id UUID PRIMARY KEY DEFAULT gen_random_uuid(),

    user_id UUID NOT NULL,

    issuer VARCHAR(500) NOT NULL,
    subject VARCHAR(500) NOT NULL,

    provider_name VARCHAR(100),

    email VARCHAR(320),
    email_verified BOOLEAN NOT NULL DEFAULT FALSE,

    created_at TIMESTAMPTZ NOT NULL DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMPTZ NOT NULL DEFAULT CURRENT_TIMESTAMP,

    last_authenticated_at TIMESTAMPTZ,

    CONSTRAINT fk_external_identities_user
        FOREIGN KEY (user_id)
        REFERENCES identity.users(id),

    CONSTRAINT uq_external_identity_issuer_subject
        UNIQUE (issuer, subject)
);

CREATE INDEX idx_external_identities_user_id
    ON identity.external_identities(user_id);

CREATE INDEX idx_external_identities_issuer
    ON identity.external_identities(issuer);
