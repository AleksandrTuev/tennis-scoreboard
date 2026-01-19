package com.dev.tennisscoreboard.util;


public final class JSPUtil {
    private static final String JSP_PATH = "/WEB-INF/jsp/%s.jsp";
    private static final String JSP_EXTENSION = "%s.jsp";
    private static final String HTML_EXTENSION = "%s.html";

    private JSPUtil() {}

    public static String getJSPPath(String fileName) {
        return JSP_PATH.formatted(fileName);
    }

    public static String getJSPFile(String fileName) {
        return JSP_EXTENSION.formatted(fileName);
    }

    public static String getHTMLFile(String fileName) {
        return HTML_EXTENSION.formatted(fileName);
    }
}
