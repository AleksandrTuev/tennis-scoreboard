package com.dev.tennisscoreboard.controller;

import com.dev.tennisscoreboard.exception.ValidationException;
import com.dev.tennisscoreboard.service.FinishedMatchesPersistenceService;
import com.dev.tennisscoreboard.util.Converter;
import com.dev.tennisscoreboard.util.JSPUtil;
import com.dev.tennisscoreboard.util.ValidateUtil;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import static com.dev.tennisscoreboard.util.ProjectConstants.START_PAGE;

import java.io.IOException;

@WebServlet("/matches")
public class MatchesServlet extends HttpServlet {
    private static final FinishedMatchesPersistenceService finishedMatchesPersistenceService
            = FinishedMatchesPersistenceService.getInstance();

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        String pageParam = req.getParameter("page");
        int currentPage = (pageParam != null) ? Integer.parseInt(pageParam) : START_PAGE;
        String namePlayer = req.getParameter("filter_by_player_name");

        try {
            if (namePlayer == null) {
                req.setAttribute("matches", finishedMatchesPersistenceService.getMatchesPage(currentPage));
            } else {
                if (namePlayer.isBlank()) {
                    req.setAttribute("matches", finishedMatchesPersistenceService.getMatchesPage(START_PAGE));
                } else {
                    ValidateUtil.validateName(namePlayer.strip());
                    req.setAttribute("matches", finishedMatchesPersistenceService.getMatchesByPlayerName(
                            Converter.convertNameForSql(namePlayer.strip()), currentPage));
                }
            }
        } catch (ValidationException e) {
            req.setAttribute("matches", finishedMatchesPersistenceService.getEmptyMatch());
        } finally {
            req.getRequestDispatcher(JSPUtil.getJSPPath("matches")).forward(req, resp);
        }
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        int page = Integer.parseInt(req.getParameter("page"));
        resp.sendRedirect("matches?page=" + page);
    }
}
