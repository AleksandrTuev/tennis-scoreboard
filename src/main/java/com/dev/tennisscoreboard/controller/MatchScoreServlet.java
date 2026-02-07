package com.dev.tennisscoreboard.controller;

import com.dev.tennisscoreboard.dto.MatchDto;
import com.dev.tennisscoreboard.exception.DaoException;
import com.dev.tennisscoreboard.exception.MatchNotFoundException;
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
    private final OngoingMatchesService ongoingMatchesService = OngoingMatchesService.getInstance();
    private final MatchScoreCalculationService matchScoreCalculationService = MatchScoreCalculationService.getInstance();
    private static String namePlayerOne = "";
    private static String namePlayerTwo = "";

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        try {
            UUID uuid = UUID.fromString(req.getParameter("uuid"));
            if (!ongoingMatchesService.existsMatch(uuid)) {
                //todo говно код - переделать
                req.setAttribute("namePlayerOne", namePlayerOne);
                req.setAttribute("namePlayerTwo", namePlayerTwo);
                resp.sendRedirect("result-match");
                return; //todo ЗАГЛУШКА
            }

            MatchDto matchDto = ongoingMatchesService.getMatch(uuid);

            req.setAttribute("match", matchDto);

            req.getRequestDispatcher(JSPUtil.getJSPPath("match-score")).forward(req, resp);

        } catch (MatchNotFoundException e) {
            resp.setStatus(HttpServletResponse.SC_NOT_FOUND);
            resp.getWriter().println(e.getMessage());
            //todo подумать что нужно вывести на экран, м.б. html страницу
//            req.setAttribute("error", e.getMessage());
//            req.getRequestDispatcher(JSPUtil.getJSPPath("new-match")).forward(req, resp);
        } catch (DaoException e) {
            resp.setStatus(HttpServletResponse.SC_INTERNAL_SERVER_ERROR);
            //todo
        }
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        try {
            UUID uuid = UUID.fromString(req.getParameter("uuid"));

            int playerId = Integer.parseInt(req.getParameter("playerId"));
            matchScoreCalculationService.calculateMatchScore(uuid, playerId);
            MatchDto match = ongoingMatchesService.getMatch(uuid);

            resp.sendRedirect("match-score?uuid=" + match.getUuid());
        } catch (MatchNotFoundException e) {
            resp.setStatus(HttpServletResponse.SC_NOT_FOUND);
            resp.getWriter().println(e.getMessage());
            //todo подумать что нужно вывести на экран, м.б. html страницу
        } catch (DaoException e) {
            resp.setStatus(HttpServletResponse.SC_INTERNAL_SERVER_ERROR);
            //todo
        }
    }
}
