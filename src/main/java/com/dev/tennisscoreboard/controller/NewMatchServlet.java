package com.dev.tennisscoreboard.controller;

import com.dev.tennisscoreboard.exception.ValidationException;
import com.dev.tennisscoreboard.service.NewMatchService;
import com.dev.tennisscoreboard.util.JSPUtil;
import com.dev.tennisscoreboard.util.Converter;
import com.dev.tennisscoreboard.util.ValidateUtil;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;

@WebServlet("/new-match")
public class NewMatchServlet extends HttpServlet {
    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        req.getRequestDispatcher(JSPUtil.getJSPPath("new-match")).forward(req, resp);
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {

        try {
            String namePlayerOne = req.getParameter("playerOne").toLowerCase();
            String namePlayerTwo = req.getParameter("playerTwo").toLowerCase();

            ValidateUtil.validateNames(namePlayerOne, namePlayerTwo);

            String matchId = NewMatchService.getInstance()
                    .createNewMatch(Converter.convertNameForSql(namePlayerOne), Converter.convertNameForSql(namePlayerTwo));

            req.setAttribute("matchId", matchId);
            resp.sendRedirect("match-score?uuid=" + matchId);
        } catch (ValidationException e) {
            req.setAttribute("error", e.getMessage());
            req.getRequestDispatcher(JSPUtil.getJSPPath("new-match")).forward(req, resp);
        }
    }
}
