-- Seed Roles
INSERT INTO roles (id, name) VALUES
(1, 'ROLE_ADMIN'),
(2, 'ROLE_MAINTAINER'),
(3, 'ROLE_VIEWER');

-- Seed Users (password is 'password' for all)
-- Use a known BCrypt hash for 'password': $2a$10$slYQmyNdGzTn7ZLBXBChFOC9f6kFjAqPhccnP6DxlWXx2lPk1C3G6
INSERT INTO users (id, username, password, enabled) VALUES
('a0eebc99-9c0b-4ef8-bb6d-6bb9bd380a11', 'admin', '$2a$10$slYQmyNdGzTn7ZLBXBChFOC9f6kFjAqPhccnP6DxlWXx2lPk1C3G6', TRUE),
('a0eebc99-9c0b-4ef8-bb6d-6bb9bd380a12', 'maintainer', '$2a$10$slYQmyNdGzTn7ZLBXBChFOC9f6kFjAqPhccnP6DxlWXx2lPk1C3G6', TRUE),
('a0eebc99-9c0b-4ef8-bb6d-6bb9bd380a13', 'viewer', '$2a$10$slYQmyNdGzTn7ZLBXBChFOC9f6kFjAqPhccnP6DxlWXx2lPk1C3G6', TRUE);

-- Seed User-Role associations
INSERT INTO users_roles (user_id, role_id) VALUES
('a0eebc99-9c0b-4ef8-bb6d-6bb9bd380a11', 1),
('a0eebc99-9c0b-4ef8-bb6d-6bb9bd380a12', 2),
('a0eebc99-9c0b-4ef8-bb6d-6bb9bd380a13', 3);

-- Seed Service for JSONPlaceholder
INSERT INTO services (id, name, base_url, headers) VALUES
('c1b9b3b3-0b1b-4b1b-8b1b-0b1b1b1b1b1b', 'JSONPlaceholder', 'https://jsonplaceholder.typicode.com', '{"Content-Type": "application/json"}');

-- Seed Endpoints
INSERT INTO endpoints (id, service_id, name, method, path) VALUES
('d2c8c2c2-0c2c-4c2c-8c2c-0c2c2c2c2c2c', 'c1b9b3b3-0b1b-4b1b-8b1b-0b1b1b1b1b1b', 'Get Post by ID', 'GET', '/posts/1'),
('e3d7d3d3-0d3d-4d3d-8d3d-0d3d3d3d3d3d', 'c1b9b3b3-0b1b-4b1b-8b1b-0b1b1b1b1b1b', 'Create Post', 'POST', '/posts'),
('f4e6e4e4-0e4e-4e4e-8e4e-0e4e4e4e4e4e', 'c1b9b3b3-0b1b-4b1b-8b1b-0b1b1b1b1b1b', 'Get Post by Dynamic ID', 'GET', '/posts/#(newPostId)');

-- Seed TestCases
INSERT INTO test_cases (id, endpoint_id, name, assertions, request_body) VALUES
('a1b2c3d4-e5f6-7890-1234-567890abcdef', 'd2c8c2c2-0c2c-4c2c-8c2c-0c2c2c2c2c2c', 'Get Post 1 and Verify User', '{"status": 200, "body.userId": 1}', NULL),
('b2c3d4e5-f6a7-8901-2345-67890abcdef1', 'e3d7d3d3-0d3d-4d3d-8d3d-0d3d3d3d3d3d', 'Create a New Post', '{"status": 201, "body.title": "My New Post"}', '{"title": "My New Post", "body": "This is the body.", "userId": 1}'),
('c3d4e5f6-a7b8-9012-3456-7890abcdef2', 'f4e6e4e4-0e4e-4e4e-8e4e-0e4e4e4e4e4e', 'Get Created Post by ID', '{"status": 200, "body.id": "#(newPostId)"}', NULL);

-- Seed Chain
INSERT INTO chains (id, name, description) VALUES
('f0a1b2c3-d4e5-f6a7-b8c9-d0e1f2a3b4c5', 'Create and Verify Post Chain', 'A chain that creates a new post and then immediately fetches it by its new ID to verify creation.');

-- Seed ChainSteps
INSERT INTO chain_steps (id, chain_id, test_case_id, step_order, data_map) VALUES
('1a2b3c4d-5e6f-7a8b-9c0d-1e2f3a4b5c6d', 'f0a1b2c3-d4e5-f6a7-b8c9-d0e1f2a3b4c5', 'b2c3d4e5-f6a7-8901-2345-67890abcdef1', 1, '{"newPostId": "$.id"}'),
('2b3c4d5e-6f7a-8b9c-0d1e-2f3a4b5c6d7e', 'f0a1b2c3-d4e5-f6a7-b8c9-d0e1f2a3b4c5', 'c3d4e5f6-a7b8-9012-3456-7890abcdef2', 2, NULL);

-- Seed Environment
INSERT INTO environments (id, name, variables) VALUES
('e0f1a2b3-c4d5-e6f7-a8b9-c0d1e2f3a4b5', 'Production', '{"api_key": "prod_key_123", "timeout": 5000}');
