package com.dev.tennisscoreboard.util;

import com.dev.tennisscoreboard.exception.ValidationException;

import static com.dev.tennisscoreboard.util.ProjectConstants.MAX_NAME_LENGTH;

public class ValidateUtil {

    private ValidateUtil() {}

    public static void validateNames(String name1, String name2) {
        checkOnNullAndEmpty(name1, name2);
        checkNameValidity(name1, name2);
        checkDuplicates(name1, name2);
        checkLengths(name1, name2);
    }

    private static void checkDuplicates(String name1, String name2) {
        if (name1.trim().equals(name2.trim())) {
            throw new ValidationException("Duplicate names invalid");
        }
    }

    private static void checkLengths(String name1, String name2) {
        if (name1.length() > MAX_NAME_LENGTH) {
            throw new ValidationException("Name PlayerOne too long");
        }
        if (name2.length() > MAX_NAME_LENGTH) {
            throw new ValidationException("Name PlayerTwo too long");
        }
    }

    private static void checkOnNullAndEmpty(String name1, String name2) {
        if ((name1.isBlank()) || (name2.isBlank())) {
            throw new ValidationException("Invalid player name");
        }
    }

    private static void checkNameValidity(String name1, String name2) {
        String regex = "^(?=.*[\\d\\p{Punct}])(?!.*\\s{2,})[\\p{L}\\s\\d\\p{Punct}]*$";
        if ((name1.matches(regex)) || (name2.matches(regex))) {
            throw new ValidationException("Invalid player name");
        }
    }
}
