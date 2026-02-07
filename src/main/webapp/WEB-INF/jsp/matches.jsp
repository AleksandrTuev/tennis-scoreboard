<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@taglib prefix="fmt" uri="http://java.sun.com/jsp/jstl/fmt" %>

<html>
<head>
  <meta charset="UTF-8">
  <meta name="viewport" content="width=device-width, initial-scale=1.0">
  <title>Tennis Scoreboard | Finished Matches</title>
  <link rel="preconnect" href="https://fonts.googleapis.com">
  <link rel="preconnect" href="https://fonts.gstatic.com" crossorigin>
  <link href="https://fonts.googleapis.com/css2?family=Poppins:wght@300;400;500;700&display=swap" rel="stylesheet">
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
    <h1>Matches</h1>
    <div class="input-container">
      <input class="input-filter" placeholder="Filter by name" type="text" />
      <div>
        <a href="#">
          <button class="btn-filter">Reset Filter</button>
        </a>
      </div>
    </div>

    <table class="table-matches">
      <tr>
          <th>Player One</th>
          <th>Player Two</th>
          <th>Winner</th>
      </tr>
      <c:forEach var="match" items="${requestScope.matches.data}" >
        <tr>
          <td>${match.playerOne.name}</td>
          <td>${match.playerTwo.name}</td>
          <td><span class="winner-name-td">${match.winner.name}</span></td>
        </tr>
      </c:forEach>
    </table>

    <div class="pagination">
<%--      <fmt:parseNumber var="pageCount" value="${(requestScope.countMatches + (requestScope.matches.pageSize - 1)) / requestScope.matches.pageSize}" integerOnly="true"/>--%>

      <c:if test="${requestScope.matches.currentPage > 1}">
        <a class="prev" href="?page=${requestScope.matches.currentPage - 1}"> < </a>
      </c:if>

      <c:set var="begin" value="${requestScope.matches.currentPage - 1 > 0 ? requestScope.matches.currentPage - 1 : 1}" />
      <c:set var="end" value="${begin + 2 > requestScope.matches.totalPages ? requestScope.matches.totalPages : begin + 2}" />

      <c:forEach begin="${begin}" end="${end}" var="i">
        <a class="num-page ${requestScope.matches.currentPage == i ? 'current' : ''}" href="?page=${i}">${i}</a>
      </c:forEach>

      <c:if test="${requestScope.matches.currentPage * requestScope.matches.pageSize < requestScope.matches.totalElements}">
        <a class="next" href="?page=${requestScope.matches.currentPage + 1}"> > </a>
      </c:if>
    </div>
  </div>
</main>
<footer>
  <div class="footer">
    <p>&copy; Tennis Scoreboard, project from <a href="https://zhukovsd.github.io/java-backend-learning-course/">zhukovsd/java-backend-learning-course</a>
      roadmap.</p>
  </div>
</footer>
</body>
</html>
