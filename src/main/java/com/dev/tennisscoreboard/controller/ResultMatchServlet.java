package com.dev.tennisscoreboard.controller;

import com.dev.tennisscoreboard.service.OngoingMatchesService;
import com.dev.tennisscoreboard.util.JSPUtil;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;

@WebServlet("/result-match")
public class ResultMatchServlet extends HttpServlet {
    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
//        req.setAttribute("namePlayerOne", OngoingMatchesService.getInstance().get);
//        req.setAttribute("namePlayerTwo", OngoingMatchesService.getInstance().getResult());

        req.setAttribute("result", OngoingMatchesService.getInstance().getResult());
        req.getRequestDispatcher(JSPUtil.getJSPPath("result-match")).forward(req, resp);
    }
}
