package com.dev.tennisscoreboard.util;

import com.dev.tennisscoreboard.exception.ValidationException;
import lombok.experimental.UtilityClass;

import static com.dev.tennisscoreboard.util.ProjectConstants.MAX_NAME_LENGTH;

@UtilityClass
public class ValidateUtil {

    public static void validateNames(String name1, String name2) {
        validateName(name1);
        validateName(name2);

        checkDuplicates(name1, name2);
        checkLengths(name1, name2);
    }

    public static void validateName(String name) {
        checkOnNullAndEmpty(name);
        checkNameValidity(name);
    }

    private static void checkDuplicates(String name1, String name2) {
        if (name1.strip().equals(name2.strip())) {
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

    private static void checkOnNullAndEmpty(String name) {
        if (name.isBlank()) {
            throw new ValidationException("Invalid player name");
        }
    }

    private static void checkNameValidity(String name) {
        String regex = "^(?=.*[\\d\\p{Punct}])(?!.*\\s{2,})[\\p{L}\\s\\d\\p{Punct}]*$";
        if (name.matches(regex)) {
            throw new ValidationException("Invalid player name");
        }
    }
}
