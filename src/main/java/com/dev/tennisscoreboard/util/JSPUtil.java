package com.dev.tennisscoreboard.util;

import lombok.experimental.UtilityClass;

@UtilityClass
public class JSPUtil {
    private static final String JSP_PATH = "/WEB-INF/jsp/%s.jsp";

    public static String getJSPPath(String fileName) {
        return JSP_PATH.formatted(fileName);
    }
}
