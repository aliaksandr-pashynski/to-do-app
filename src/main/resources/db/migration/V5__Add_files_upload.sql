CREATE SEQUENCE files_id_seq START 1 INCREMENT 1;

-- Create the user_files table
CREATE TABLE user_files (
    id BIGINT PRIMARY KEY DEFAULT nextval('files_id_seq'),
    name VARCHAR(255) NOT NULL,
    image_data BYTEA NOT NULL,
    mime_type VARCHAR(255) NOT NULL,
    file_size BIGINT NOT NULL,
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    user_id BIGINT,
    foreign key (user_id) references users(id)
);