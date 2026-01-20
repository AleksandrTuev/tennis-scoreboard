package com.dev.tennisscoreboard.util;


public final class JSPUtil {
    private static final String JSP_PATH = "/WEB-INF/jsp/%s.jsp";

    private JSPUtil() {}

    public static String getJSPPath(String fileName) {
        return JSP_PATH.formatted(fileName);
    }
}
