CREATE TABLE deactivated_tokens (
    id UUID PRIMARY KEY,
    added_at TIMESTAMP NOT NULL,
    keep_until TIMESTAMP NOT NULL
);