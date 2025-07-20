CREATE TYPE task_status AS ENUM (
    'not_started',
    'in_progress',
    'blocked',
    'completed',
    'archived'
);

CREATE TYPE task_priority AS ENUM (
    'low',
    'medium',
    'high',
    'critical'
);

ALTER TABLE tasks ADD COLUMN status task_status NOT NULL DEFAULT 'not_started';
ALTER TABLE tasks ADD COLUMN priority task_priority NOT NULL DEFAULT 'medium';