package com.dev.tennisscoreboard.util;

import lombok.experimental.UtilityClass;

@UtilityClass
public class Converter {

    public static String convertNameForSql(String playerName) {
        String[] parts = playerName.split(" ");

        if (parts.length > 1) {
            for (int i = 0; i < parts.length; i++) {
                if (!parts[i].isEmpty()) {
                    parts[i] = parts[i].substring(0, 1).toUpperCase() + parts[i].substring(1);
                }
            }
        } else {
            parts[0] = parts[0].substring(0, 1).toUpperCase() + parts[0].substring(1);
        }

        return String.join(" ", parts).trim();
    }
}
