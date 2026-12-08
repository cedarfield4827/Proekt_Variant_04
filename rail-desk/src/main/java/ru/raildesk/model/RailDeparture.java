package ru.raildesk.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;
import java.util.Locale;

@Entity
@Table(name = "departures")
public class RailDeparture {

    private static final DateTimeFormatter CLOCK = DateTimeFormatter.ofPattern("HH:mm");

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "train_number", nullable = false, length = 4)
    private String trainNumber;

    @Column(nullable = false, length = 60)
    private String destination;

    @Column(name = "departure_time", nullable = false)
    private LocalTime departureTime;

    @Column(name = "free_seats", nullable = false)
    private int freeSeats;

    @Column(nullable = false)
    private int fare;

    protected RailDeparture() {
    }

    public RailDeparture(String trainNumber, String destination, LocalTime departureTime,
            int freeSeats, int fare) {
        update(trainNumber, destination, departureTime, freeSeats, fare);
    }

    public void update(String trainNumber, String destination, LocalTime departureTime,
            int freeSeats, int fare) {
        String number = trainNumber == null ? "" : trainNumber.strip().toUpperCase(Locale.ROOT);
        String station = destination == null ? "" : destination.strip();

        if (!number.matches("[0-9]{3}[А-ЯЁ]")) {
            throw new IllegalArgumentException("Номер поезда должен состоять из трёх цифр и русской буквы.");
        }
        if (station.isEmpty() || station.length() > 60) {
            throw new IllegalArgumentException("Укажите станцию назначения длиной от 1 до 60 символов.");
        }
        if (departureTime == null || departureTime.getSecond() != 0 || departureTime.getNano() != 0) {
            throw new IllegalArgumentException("Укажите время отправления в часах и минутах.");
        }
        if (freeSeats < 0 || freeSeats > 999) {
            throw new IllegalArgumentException("Количество мест должно быть от 0 до 999.");
        }
        if (fare < 1 || fare > 100000) {
            throw new IllegalArgumentException("Цена должна быть от 1 до 100 000 рублей.");
        }
        this.trainNumber = number;
        this.destination = station;
        this.departureTime = departureTime;
        this.freeSeats = freeSeats;
        this.fare = fare;
    }

    public Long getId() {
        return id;
    }

    public String getTrainNumber() {
        return trainNumber;
    }

    public String getDestination() {
        return destination;
    }

    public String getDepartureClock() {
        return departureTime.format(CLOCK);
    }

    public int getFreeSeats() {
        return freeSeats;
    }

    public int getFare() {
        return fare;
    }
}
