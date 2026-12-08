<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<!doctype html>
<html lang="ru">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1">
    <title>Отправления — железнодорожная касса</title>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/desk.css">
</head>
<body>
<%@ include file="/WEB-INF/jspf/header.jspf" %>
<main class="wrap">
    <div class="toolbar">
        <h1>Отправления</h1>
        <a class="button" href="${pageContext.request.contextPath}/departures?action=new">Добавить рейс</a>
    </div>
    <c:if test="${notice eq 'added'}"><p class="feedback" role="status">Рейс добавлен.</p></c:if>
    <c:if test="${notice eq 'changed'}"><p class="feedback" role="status">Карточка обновлена.</p></c:if>

    <div class="table-wrap">
        <table>
            <thead>
                <tr>
                    <th scope="col">Поезд</th><th scope="col">Станция назначения</th>
                    <th scope="col">Отправление</th><th scope="col">Свободные места</th>
                    <th scope="col">Цена, руб.</th><th scope="col">Действие</th>
                </tr>
            </thead>
            <tbody>
                <c:forEach var="trip" items="${departures}">
                    <tr>
                        <th scope="row">${trip.trainNumber}</th>
                        <td><c:out value="${trip.destination}"/></td>
                        <td>${trip.departureClock}</td>
                        <td class="${trip.freeSeats eq 0 ? 'sold' : ''}">${trip.freeSeats eq 0 ? 'Мест нет' : trip.freeSeats}</td>
                        <td>${trip.fare}</td>
                        <td><a href="${pageContext.request.contextPath}/departures?action=edit&amp;id=${trip.id}">Изменить</a></td>
                    </tr>
                </c:forEach>
                <c:if test="${empty departures}">
                    <tr><td colspan="6">В расписании пока нет рейсов.</td></tr>
                </c:if>
            </tbody>
        </table>
    </div>
</main>
<%@ include file="/WEB-INF/jspf/footer.jspf" %>
</body>
</html>
