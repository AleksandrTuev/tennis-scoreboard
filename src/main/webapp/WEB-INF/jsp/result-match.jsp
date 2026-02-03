<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@taglib prefix="fn" uri="http://java.sun.com/jsp/jstl/functions" %>

<html>
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Tennis Scoreboard | Match Score</title>
    <link rel="preconnect" href="https://fonts.googleapis.com">
    <link rel="preconnect" href="https://fonts.gstatic.com" crossorigin>
    <link href="https://fonts.googleapis.com/css2?family=Poppins:wght@300;400;500;700&display=swap" rel="stylesheet">
    <link rel="preconnect" href="https://fonts.googleapis.com">
    <link rel="preconnect" href="https://fonts.gstatic.com" crossorigin>
    <link href="https://fonts.googleapis.com/css2?family=Roboto+Mono:wght@300&display=swap" rel="stylesheet">
    <link rel="stylesheet" href="../../css/style.css">

    <script src="../../js/app.js"></script>
</head>
<body>
<header class="header">
    <section class="nav-header">
        <div class="brand">
            <div class="nav-toggle">
                <img src="../../images/menu.png" alt="Logo" class="logo">
            </div>
            <span class="logo-text">TennisScoreboard</span>
        </div>
        <div>
            <nav class="nav-links">
                <a class="nav-link" href="../../index.html">Home</a>
                <a class="nav-link" href="matches">Matches</a>
            </nav>
        </div>
    </section>
</header>
<main>
    <div class="container">
        <h1>Match result</h1>
        <div class="match-result-image"></div>
        <section class="score">
            <table class="table">
                <tr class="table-text">
                    <th class="table-text">${sessionScope.namePlayerOne} VS ${sessionScope.namePlayerTwo}</th>
                </tr>
            </table>
            <table class="table">
                <thead class="result">
                <tr>
                    <th class="table-text">Sets</th>
                    <th class="table-text">Games</th>
                </tr>
                </thead>
                <tbody>
                <tr class="sets">
<%--                    <td class="table-text">1</td>--%>
<%--                    <td class="table-text">5-7</td>--%>

<%--                    <c:forEach var="index" begin="0" end="${fn:length(requestScope.result)}">--%>
<%--                        <td class="table-text">var</td>--%>
<%--                        <td class="table-text">${requestScope.result}</td>--%>
<%--                    </c:forEach>--%>

<%--                    <c:forEach var="index" begin="0" end="${fn:length(requestScope.result) - 1}">--%>
<%--                        <tr>--%>
<%--                            <td class="table-text"> + 1</td>--%>
<%--                            <td class="table-text">${requestScope.result[index]}</td>--%>

<%--                        </tr>--%>
<%--                    </c:forEach>--%>
                    <c:forEach var="item" items="${requestScope.result}" varStatus="status">
                        <tr>
                            <td class="table-text">${status.index + 1}</td>
                            <td class="table-text">${item}</td>

                        </tr>
                    </c:forEach>
                </tr>
                </tbody>
            </table>
        </section>
    </div>
</main>
<footer>
    <div class="footer">
        <p>&copy; Tennis Scoreboard, project from <a href="https://zhukovsd.github.io/java-backend-learning-course/">zhukovsd/java-backend-learning-course</a> roadmap.</p>
    </div>
</footer>
</body>
</html>