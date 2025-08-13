-- Insert sample users (H2 compatible)
INSERT INTO users (username, password, email, role) VALUES
('admin', '$2a$10$dPsdAs4OwO18KB9QlP7PSuJ8xxJlcWI6zS9QrHIirPDs.yPDgxhHO', 'admin@example.com', 'ADMIN'),
('leader1', '$2a$10$dPsdAs4OwO18KB9QlP7PSuJ8xxJlcWI6zS9QrHIirPDs.yPDgxhHO', 'leader1@example.com', 'CLUB_LEADER'),
('student1', '$2a$10$dPsdAs4OwO18KB9QlP7PSuJ8xxJlcWI6zS9QrHIirPDs.yPDgxhHO', 'student1@example.com', 'STUDENT'),
('student2', '$2a$10$dPsdAs4OwO18KB9QlP7PSuJ8xxJlcWI6zS9QrHIirPDs.yPDgxhHO', 'student2@example.com', 'STUDENT'),
('student3', '$2a$10$dPsdAs4OwO18KB9QlP7PSuJ8xxJlcWI6zS9QrHIirPDs.yPDgxhHO', 'student3@example.com', 'STUDENT');

-- Insert clubs (H2 compatible)
INSERT INTO clubs (name, description, leader_id) VALUES
('Robotics Club', 'Exploring robotics and AI.', 2),
('Music Club', 'For music lovers and performers.', NULL),
('Photography Club', 'Capture beautiful moments together.', NULL);

-- Insert memberships (H2 compatible)
INSERT INTO memberships (user_id, club_id, status) VALUES
(3, 1, 'APPROVED'),
(4, 1, 'APPROVED'),
(5, 1, 'PENDING'),
(3, 2, 'APPROVED'),
(4, 2, 'APPROVED'),
(5, 3, 'APPROVED');

-- Insert activities (H2 compatible)
INSERT INTO activities (club_id, title, description, date) VALUES
(1, 'Robotics Workshop', 'Learn about building robots.', '2025-09-15 10:00:00'),
(2, 'Music Jam Session', 'Join us for an evening of music!', '2025-09-20 18:00:00'),
(3, 'Photo Walk', 'Explore the campus with your camera.', '2025-09-25 14:00:00');

-- Insert chat messages (H2 compatible)
INSERT INTO chat_messages (sender, content, timestamp, club_id) VALUES
('student1', 'Hello everyone!', NOW(), 1),
('student2', 'Great to be here!', NOW(), 1),
('student1', 'Music lovers unite!', NOW(), 2);
