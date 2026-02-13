package com.dev.tennisscoreboard.controller;

import com.dev.tennisscoreboard.dto.FinishedMatchDto;
import com.dev.tennisscoreboard.dto.MatchDto;
import com.dev.tennisscoreboard.exception.DaoException;
import com.dev.tennisscoreboard.exception.MatchNotFoundException;
import com.dev.tennisscoreboard.service.FinishedMatchesPersistenceService;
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

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        try {
            UUID uuid = UUID.fromString(req.getParameter("uuid"));
            if (ongoingMatchesService.existsMatch(uuid)) {
                MatchDto matchDto = ongoingMatchesService.getMatchDto(uuid);
                req.setAttribute("match", matchDto);
                req.getRequestDispatcher(JSPUtil.getJSPPath("match-score")).forward(req, resp);
            } else {
//                FinishedMatchDto finishedMatchDto = finishedMatchesPersistenceService.getMatch(uuid);
                resp.sendRedirect("result-match");
            }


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

//            matchScoreCalculationService.calculateMatchScore(uuid, playerId);
            ongoingMatchesService.updateMatch(uuid, playerId);

            if (ongoingMatchesService.isMatchOver()) {
                MatchDto match = ongoingMatchesService.deleteMatch(uuid);
                req.setAttribute("match", match);
                req.getRequestDispatcher(JSPUtil.getJSPPath("result-match")).forward(req, resp);
            } else {
                resp.sendRedirect("match-score?uuid=" + uuid);
            }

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
