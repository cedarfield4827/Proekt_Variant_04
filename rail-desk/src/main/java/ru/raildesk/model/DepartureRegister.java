package ru.raildesk.model;

import jakarta.ejb.Stateless;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import java.time.LocalTime;
import java.util.List;

@Stateless
public class DepartureRegister {

    @PersistenceContext(unitName = "railDesk")
    private EntityManager database;

    public List<RailDeparture> schedule() {
        return database.createQuery(
                "select d from RailDeparture d order by d.departureTime, d.id",
                RailDeparture.class).getResultList();
    }

    public RailDeparture find(long id) {
        return database.find(RailDeparture.class, id);
    }

    public void add(String number, String destination, LocalTime time, int seats, int fare) {
        database.persist(new RailDeparture(number, destination, time, seats, fare));
    }

    public boolean edit(long id, String number, String destination, LocalTime time,
            int seats, int fare) {
        RailDeparture departure = find(id);
        if (departure == null) {
            return false;
        }
        // Изменения сохраняются при завершении транзакции.
        departure.update(number, destination, time, seats, fare);
        return true;
    }
}
