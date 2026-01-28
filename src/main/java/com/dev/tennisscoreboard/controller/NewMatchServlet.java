package com.dev.tennisscoreboard.controller;

import com.dev.tennisscoreboard.service.NewMatchService;
import com.dev.tennisscoreboard.util.JSPUtil;
import com.dev.tennisscoreboard.util.Converter;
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
        String playerOne = Converter.convertNameForSql(req.getParameter("playerOne"));
        String playerTwo = Converter.convertNameForSql(req.getParameter("playerTwo"));

        String matchId = NewMatchService.getInstance().createNewMatch(playerOne, playerTwo);
        //todo получить id матче и сделать переход на
        // /match-score?uuid=$match_id
        req.setAttribute("matchId", matchId);
        resp.sendRedirect("match-score?uuid=" + matchId);
    }
}
