INSERT INTO vehicles (brand, model, daily_rate, available) VALUES 
('Toyota', 'Corolla', 45.00, true),
('Honda', 'Civic', 50.00, true),
('BMW', 'Serie 3', 120.00, false),
('Mercedes', 'Classe A', 110.00, true),
('Audi', 'A4', 105.00, true),
('Peugeot', '308', 40.00, true),
('Renault', 'Megane', 42.00, false),
('Ford', 'Focus', 38.00, true);

INSERT INTO bookings (client_name, booking_date, number_of_days, car_id) VALUES 
('Jean Dupont', '2026-01-15', 3, 1),
('Marie Martin', '2026-01-20', 5, 2),
('Pierre Dubois', '2026-01-18', 2, 4),
('Sophie Bernard', '2026-01-22', 7, 5),
('Luc Thomas', '2026-01-25', 4, 6);
