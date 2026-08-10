-- SmartTour360 Seed Data

INSERT INTO users (name, email, password_hash, role) VALUES
('System Admin', 'admin@smarttour360.com', '$2a$12$eImiTXuWVxfM37uY4JANjO5E/8vM6n', 'admin'),
('John Customer', 'john@example.com', '$2a$12$eImiTXuWVxfM37uY4JANjO5E/8vM6n', 'customer'),
('Dave Driver', 'dave.driver@smarttour360.com', '$2a$12$eImiTXuWVxfM37uY4JANjO5E/8vM6n', 'driver'),
('Grace Guide', 'grace.guide@smarttour360.com', '$2a$12$eImiTXuWVxfM37uY4JANjO5E/8vM6n', 'guide')
ON CONFLICT DO NOTHING;

INSERT INTO tours (title, description, location, price, duration_days) VALUES
('Grand Canyon Explorer', 'Full day guided tour across famous viewpoints.', 'Arizona, USA', 199.99, 1),
('Paris Historical Walk', '3-day walking tour of iconic landmarks.', 'Paris, France', 499.00, 3)
ON CONFLICT DO NOTHING;
