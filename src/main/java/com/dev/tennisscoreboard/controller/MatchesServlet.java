package com.dev.tennisscoreboard.controller;

import com.dev.tennisscoreboard.service.MatchesService;
import com.dev.tennisscoreboard.util.JSPUtil;
import com.dev.tennisscoreboard.util.ProjectConstants;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import static com.dev.tennisscoreboard.util.ProjectConstants.START_PAGE;

import java.io.IOException;

@WebServlet ("/matches")
public class MatchesServlet extends HttpServlet {
    private static final MatchesService matchesService = MatchesService.getInstance();

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        String pageParam = req.getParameter("page");
        int currentPage = (pageParam != null) ? Integer.parseInt(pageParam) : START_PAGE;

        req.setAttribute("matches",MatchesService.getInstance().getMatchesPage(currentPage));
        req.getRequestDispatcher(JSPUtil.getJSPPath("matches")).forward(req, resp);
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        //todo будет работать когда будем вносить данный в поисковую строку - ПРОВЕРИТЬ ТЕОРИЮ
        int page = Integer.parseInt(req.getParameter("page"));
        resp.sendRedirect("matches?page=" + page);
    }
}
