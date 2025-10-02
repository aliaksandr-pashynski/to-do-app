ALTER TABLE tasks ADD COLUMN sub_id UUID;
DROP TABLE deactivated_tokens;
ALTER TABLE tasks DROP COLUMN user_id;
ALTER TABLE user_files  DROP COLUMN user_id;
DROP TABLE users;
DROP TABLE roles;
DROP TABLE user_files;
DROP SEQUENCE files_id_seq;