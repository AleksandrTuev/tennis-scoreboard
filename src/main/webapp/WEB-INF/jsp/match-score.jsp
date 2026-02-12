<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>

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
    <h1>Current match</h1>
    <div class="current-match-image"></div>
    <section class="match-result">
      <table class="table">
        <thead class="result">
        <tr>
          <th class="table-text">Player</th>
          <th class="table-text">Sets</th>
          <th class="table-text">Games</th>
          <th class="table-text">Points</th>
        </tr>
        </thead>
        <tbody>
        <tr class="player1">
<%--          <td class="table-text">Rafael Nadal</td>--%>
          <td class="table-text">${requestScope.match.playerOne.name}</td>
          <td class="table-text">${requestScope.match.score.playerOneSets}</td>
          <td class="table-text">${requestScope.match.score.playerOneGames}</td>
          <td class="table-text">${requestScope.match.score.playerOnePoints.value}</td>
<%--          <td class="table-text">--%>
<%--            <div class="score-btn">Score</div>--%>
<%--          </td>--%>
          <td class="table-text">
              <form action="match-score" method="post">
                  <input type="hidden" name="uuid" value="${requestScope.match.uuid}">
                  <input type="hidden" name="playerId" value="${requestScope.match.playerOne.id}">
<%--                  <div class="score-btn">Score</div>--%>
                  <button type="submit" class="score-btn">Score</button>
              </form>
          </td>
        </tr>
        <tr class="player2">
<%--          <td class="table-text">Roger Federer</td>--%>
          <td class="table-text">${requestScope.match.playerTwo.name}</td>
          <td class="table-text">${requestScope.match.score.playerTwoSets}</td>
          <td class="table-text">${requestScope.match.score.playerTwoGames}</td>
          <td class="table-text">${requestScope.match.score.playerTwoPoints.value}</td>
          <td class="table-text">
            <form action="match-score" method="post">
                <input type="hidden" name="uuid" value="${requestScope.match.uuid}">
                <input type="hidden" name="playerId" value="${requestScope.match.playerTwo.id}">
<%--                <div class="score-btn">Score</div>--%>
                <button type="submit" class="score-btn">Score</button>
            </form>
          </td>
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
