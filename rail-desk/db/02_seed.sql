INSERT INTO departures (train_number, destination, departure_time, free_seats, fare)
SELECT sample.train_number, sample.destination, sample.departure_time,
       sample.free_seats, sample.fare
FROM (VALUES
    ('073Е', 'Тобольск', TIME '07:40', 16, 1580),
    ('109М', 'Тюмень', TIME '12:15', 24, 2470),
    ('045Е', 'Екатеринбург-Пассажирский', TIME '20:50', 0, 3920)
) AS sample(train_number, destination, departure_time, free_seats, fare)
WHERE NOT EXISTS (SELECT 1 FROM departures);
