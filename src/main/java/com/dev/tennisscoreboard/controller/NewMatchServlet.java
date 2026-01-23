package com.dev.tennisscoreboard.controller;

import com.dev.tennisscoreboard.service.NewMatchService;
import com.dev.tennisscoreboard.util.JSPUtil;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;

@WebServlet ("/new-match")
public class NewMatchServlet extends HttpServlet {
    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        req.getRequestDispatcher(JSPUtil.getJSPPath("new-match")).forward(req, resp);
//        req.getRequestDispatcher("/test.jsp").forward(req, resp);
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        String playerOne = req.getParameter("playerOne").toLowerCase().trim();
        String playerTwo = req.getParameter("playerTwo").toLowerCase().trim();

        String matchId = NewMatchService.getInstance().createNewMatch(playerOne, playerTwo);
        //todo получить id матче и сделать переход на
        // /match-score?uuid=$match_id
        resp.sendRedirect("match-score?uuid=" + matchId);
    }
}
