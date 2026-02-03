package com.dev.tennisscoreboard.controller;

import com.dev.tennisscoreboard.model.Match;
import com.dev.tennisscoreboard.model.Player;
import com.dev.tennisscoreboard.service.MatchScoreCalculationService;
import com.dev.tennisscoreboard.service.OngoingMatchesService;
import com.dev.tennisscoreboard.util.JSPUtil;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;
import java.util.UUID;

@WebServlet ("/match-score")
public class MatchScoreServlet extends HttpServlet {
    private static String namePlayerOne = "";
    private static String namePlayerTwo = "";

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        UUID uuid = UUID.fromString(req.getParameter("uuid"));
            if (!OngoingMatchesService.getInstance().existsMatch(uuid)) {
//                req.setAttribute("result", OngoingMatchesService.getInstance().getResult());
                //todo говно код - переделать
                req.getSession().setAttribute("namePlayerOne", namePlayerOne);
                req.getSession().setAttribute("namePlayerTwo", namePlayerTwo);
                resp.sendRedirect("result-match");
                return; //todo ЗАГЛУШКА
            }

        Match match = OngoingMatchesService.getInstance().getMatch(uuid);

        namePlayerOne = match.getPlayer1().name();
        namePlayerTwo = match.getPlayer2().name();

        Player player1 = match.getPlayer1();
        Player player2 = match.getPlayer2();

        req.setAttribute("match", match);
        req.setAttribute("playerOne", player1);
        req.setAttribute("playerTwo", player2);

        req.getRequestDispatcher(JSPUtil.getJSPPath("match-score")).forward(req, resp);
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        UUID uuid = UUID.fromString(req.getParameter("uuid"));
        Match match = OngoingMatchesService.getInstance().getMatch(uuid);

        int playerId = Integer.parseInt(req.getParameter("playerId"));
        MatchScoreCalculationService.getInstance().calculateMatchScore(uuid, playerId);

//        req.setAttribute("match", match);

        resp.sendRedirect("match-score?uuid=" + match.getId());
    }
}
