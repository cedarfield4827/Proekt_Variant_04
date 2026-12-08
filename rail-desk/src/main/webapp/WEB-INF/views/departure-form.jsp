<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<!doctype html>
<html lang="ru">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1">
    <title>Карточка рейса — железнодорожная касса</title>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/desk.css">
</head>
<body>
<%@ include file="/WEB-INF/jspf/header.jspf" %>
<main class="wrap">
    <a class="back" href="${pageContext.request.contextPath}/departures">К расписанию</a>
    <h1>${empty id ? 'Новый рейс' : 'Редактирование рейса'}</h1>

    <form method="post" action="${pageContext.request.contextPath}/departures">
        <c:if test="${not empty id}"><input type="hidden" name="id" value="${id}"></c:if>
        <c:if test="${not empty error}"><p class="error" role="alert"><c:out value="${error}"/></p></c:if>
        <div class="fields">
            <div>
                <label for="number">Номер поезда</label>
                <input id="number" name="number" maxlength="4" placeholder="036Е" required
                       value="<c:out value='${number}'/>">
            </div>
            <div>
                <label for="time">Время отправления</label>
                <input id="time" name="time" type="time" required value="<c:out value='${time}'/>">
            </div>
            <div class="wide">
                <label for="destination">Станция назначения</label>
                <input id="destination" name="destination" maxlength="60" required
                       value="<c:out value='${destination}'/>">
            </div>
            <div>
                <label for="seats">Свободные места</label>
                <input id="seats" name="seats" type="number" min="0" max="999" required
                       value="<c:out value='${seats}'/>">
            </div>
            <div>
                <label for="fare">Цена, руб.</label>
                <input id="fare" name="fare" type="number" min="1" max="100000" required
                       value="<c:out value='${fare}'/>">
            </div>
        </div>
        <div class="actions">
            <button class="button" type="submit">Сохранить рейс</button>
            <a href="${pageContext.request.contextPath}/departures">Отмена</a>
        </div>
    </form>
</main>
<%@ include file="/WEB-INF/jspf/footer.jspf" %>
</body>
</html>
