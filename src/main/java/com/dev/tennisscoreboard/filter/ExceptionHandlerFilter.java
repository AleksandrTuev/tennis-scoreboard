package com.dev.tennisscoreboard.filter;

import com.dev.tennisscoreboard.exception.DaoException;
import com.dev.tennisscoreboard.exception.MatchNotFoundException;
import com.dev.tennisscoreboard.exception.ValidationException;
import com.dev.tennisscoreboard.util.JSPUtil;
import jakarta.servlet.*;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;

public class ExceptionHandlerFilter implements Filter {
    @Override
    public void doFilter(ServletRequest servletRequest, ServletResponse servletResponse, FilterChain filterChain) throws IOException, ServletException {
        HttpServletRequest req = (HttpServletRequest) servletRequest;
        HttpServletResponse resp = (HttpServletResponse) servletResponse;

        try {
            String servletPath = req.getServletPath().replace("/", "");
            req.setAttribute("errorView", servletPath);

            filterChain.doFilter(servletRequest, servletResponse);
        } catch (Exception e) {
            Throwable cause = e;
            while (cause.getCause() != null) {
                cause = cause.getCause();
            }

            if (cause instanceof ValidationException) {
                req.setAttribute("error", cause.getMessage());
                String view = (String) req.getAttribute("errorView");
                String forwardPath = JSPUtil.getJSPPath(view);
                req.getRequestDispatcher(forwardPath).forward(req, resp);
            } else if (cause instanceof MatchNotFoundException) {
                resp.setStatus(HttpServletResponse.SC_NOT_FOUND);
                resp.getWriter().println(e.getMessage());
            } else if (cause instanceof DaoException) {
                resp.setStatus(HttpServletResponse.SC_INTERNAL_SERVER_ERROR);
                resp.getWriter().println(cause.getMessage());
            }
        }
    }
}
