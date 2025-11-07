INSERT INTO users (username, password, email, role)
VALUES
('admin', '$2a$10$J3n8K9z9z9z9z9z9z9z9z.HASH_ADMIN_PASSWORD_HERE', 'admin@csdl.com', 'ADMIN')
ON DUPLICATE KEY UPDATE username = username;