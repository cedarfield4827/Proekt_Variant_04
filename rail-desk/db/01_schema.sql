CREATE TABLE IF NOT EXISTS departures (
    id bigint GENERATED ALWAYS AS IDENTITY PRIMARY KEY,
    train_number varchar(4) NOT NULL CHECK (train_number ~ '^[0-9]{3}[А-ЯЁ]$'),
    destination varchar(60) NOT NULL CHECK (btrim(destination) <> ''),
    departure_time time(0) NOT NULL CHECK (extract(second FROM departure_time) = 0),
    free_seats integer NOT NULL CHECK (free_seats BETWEEN 0 AND 999),
    fare integer NOT NULL CHECK (fare BETWEEN 1 AND 100000)
);
