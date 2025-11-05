-- Single shop row
INSERT INTO shop (id, name) VALUES (1, 'Brother''s Auto Service');

-- Mon–Sat 08:00–18:00, Sunday closed
INSERT INTO shop_hours (shop_id, day_of_week, open_time, close_time) VALUES
(1, 1, '08:00', '18:00'),
(1, 2, '08:00', '18:00'),
(1, 3, '08:00', '18:00'),
(1, 4, '08:00', '18:00'),
(1, 5, '08:00', '18:00'),
(1, 6, '08:00', '16:00');

-- A few services
INSERT INTO service_items (name, default_duration_min) VALUES
('Oil Change', 45),
('Tire Rotation', 30),
('Brake Inspection', 30);
