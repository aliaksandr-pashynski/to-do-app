CREATE SEQUENCE roles_id_seq;

CREATE TABLE roles (
    id INTEGER PRIMARY KEY DEFAULT nextval('roles_id_seq'),
    name VARCHAR(50) NOT NULL UNIQUE,
    created_at TIMESTAMP WITH TIME ZONE DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMP WITH TIME ZONE DEFAULT CURRENT_TIMESTAMP
);

ALTER SEQUENCE roles_id_seq OWNED BY roles.id;

CREATE SEQUENCE users_id_seq;

CREATE TABLE users (
    id INTEGER PRIMARY KEY DEFAULT nextval('users_id_seq'),
    email VARCHAR(255) NOT NULL UNIQUE,
    password VARCHAR(255) NOT NULL,
    created_at TIMESTAMP WITH TIME ZONE DEFAULT CURRENT_TIMESTAMP,
    is_enabled BOOLEAN DEFAULT true,
    role_id INTEGER,
    FOREIGN KEY (role_id) REFERENCES roles(id)
);

ALTER SEQUENCE users_id_seq OWNED BY users.id;

INSERT INTO roles (name) VALUES ('admin'), ('app_user');