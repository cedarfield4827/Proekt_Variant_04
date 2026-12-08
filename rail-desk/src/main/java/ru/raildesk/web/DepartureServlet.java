package ru.raildesk.web;

import jakarta.ejb.EJB;
import jakarta.ejb.EJBException;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.time.LocalTime;
import java.time.format.DateTimeParseException;
import ru.raildesk.model.DepartureRegister;
import ru.raildesk.model.RailDeparture;

public class DepartureServlet extends HttpServlet {

    @EJB
    private DepartureRegister register;

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        String action = request.getParameter("action");
        switch (action == null ? "" : action) {
            case "new" -> showForm(request, response);
            case "edit" -> openDeparture(request, response);
            default -> {
                request.setAttribute("departures", register.schedule());
                request.setAttribute("notice", request.getParameter("notice"));
                request.getRequestDispatcher("/WEB-INF/views/schedule.jsp").forward(request, response);
            }
        }
    }

    private void openDeparture(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        Long id = idOf(request.getParameter("id"));
        RailDeparture departure = id == null ? null : register.find(id);
        if (departure == null) {
            response.sendError(HttpServletResponse.SC_NOT_FOUND);
            return;
        }
        request.setAttribute("id", departure.getId());
        request.setAttribute("number", departure.getTrainNumber());
        request.setAttribute("destination", departure.getDestination());
        request.setAttribute("time", departure.getDepartureClock());
        request.setAttribute("seats", departure.getFreeSeats());
        request.setAttribute("fare", departure.getFare());
        showForm(request, response);
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        request.setCharacterEncoding("UTF-8");
        String rawId = request.getParameter("id");
        Long id = idOf(rawId);
        if (rawId != null && id == null) {
            response.sendError(HttpServletResponse.SC_BAD_REQUEST);
            return;
        }

        String number = request.getParameter("number");
        String destination = request.getParameter("destination");
        String time = request.getParameter("time");
        String seats = request.getParameter("seats");
        String fare = request.getParameter("fare");
        request.setAttribute("id", id);
        request.setAttribute("number", number);
        request.setAttribute("destination", destination);
        request.setAttribute("time", time);
        request.setAttribute("seats", seats);
        request.setAttribute("fare", fare);

        try {
            LocalTime departureTime = parseTime(time);
            int freeSeats = parseInteger(seats, "Количество мест");
            int price = parseInteger(fare, "Цена");
            if (id == null) {
                register.add(number, destination, departureTime, freeSeats, price);
            } else if (!register.edit(id, number, destination, departureTime, freeSeats, price)) {
                response.sendError(HttpServletResponse.SC_NOT_FOUND);
                return;
            }
        } catch (IllegalArgumentException invalid) {
            showError(request, response, invalid.getMessage());
            return;
        } catch (EJBException failed) {
            if (failed.getCausedByException() instanceof IllegalArgumentException invalid) {
                showError(request, response, invalid.getMessage());
                return;
            }
            throw failed;
        }
        // Обновление страницы после перенаправления повторяет только чтение списка.
        String notice = id == null ? "added" : "changed";
        response.sendRedirect(request.getContextPath() + "/departures?notice=" + notice);
    }

    private static Long idOf(String value) {
        try {
            long id = Long.parseLong(value);
            return id > 0 ? id : null;
        } catch (NumberFormatException invalid) {
            return null;
        }
    }

    private static LocalTime parseTime(String text) {
        if (text == null || !text.matches("[0-9]{2}:[0-9]{2}")) {
            throw new IllegalArgumentException("Укажите время в формате ЧЧ:ММ.");
        }
        try {
            return LocalTime.parse(text);
        } catch (DateTimeParseException invalid) {
            throw new IllegalArgumentException("Укажите время в пределах от 00:00 до 23:59.");
        }
    }

    private static int parseInteger(String text, String field) {
        try {
            return Integer.parseInt(text);
        } catch (NumberFormatException invalid) {
            throw new IllegalArgumentException(field + " указывается целым числом.");
        }
    }

    private void showError(HttpServletRequest request, HttpServletResponse response, String message)
            throws ServletException, IOException {
        response.setStatus(HttpServletResponse.SC_BAD_REQUEST);
        request.setAttribute("error", message);
        showForm(request, response);
    }

    private void showForm(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        request.getRequestDispatcher("/WEB-INF/views/departure-form.jsp").forward(request, response);
    }
}
