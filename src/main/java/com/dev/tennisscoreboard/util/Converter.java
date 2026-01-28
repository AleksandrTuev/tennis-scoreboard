package com.dev.tennisscoreboard.util;

public class Converter {
    private Converter() {}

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

//    public static String convertNameForFrontend(String playerName) {
//        //todo обработать моменты когда несколько пробелов подряд или есть символы
//        //todo ЛИБО не делать обработку, а отправить её на Validate припередачи с фронта и там отсекать ненужный формат
//        //todo -нельзя передавать пустую строку
//        //todo -строку содержащую символы, цифры, больше одно пробела подряд
//        //todo -длина строки
//        String[] parts = playerName.split(" ");
//
//        if (parts.length > 1) {
//            for (int i = 0; i < parts.length; i++) {
//                if (!parts[i].isEmpty()) {
//                    parts[i] = parts[i].substring(0, 1).toUpperCase() + parts[i].substring(1);
//                }
//            }
//        } else {
//            parts[0] = parts[0].substring(0, 1).toUpperCase() + parts[0].substring(1);
//        }
//
//        return String.join(" ", parts);
//    }
}
