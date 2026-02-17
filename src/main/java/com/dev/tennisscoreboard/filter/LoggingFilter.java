package com.dev.tennisscoreboard.filter;

import jakarta.servlet.*;
import jakarta.servlet.http.HttpServletRequest;

import java.io.IOException;

public class LoggingFilter implements Filter {
    @Override
    public void doFilter(ServletRequest request, ServletResponse response, FilterChain chain)
            throws IOException, ServletException {
        HttpServletRequest req = (HttpServletRequest) request;

        System.out.println("[" + req.getMethod() + "] " + req.getRequestURI()
                           + (req.getQueryString() != null ? "?" + req.getQueryString() : ""));

        chain.doFilter(request, response);
    }
}
