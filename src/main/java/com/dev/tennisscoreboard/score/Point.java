package com.dev.tennisscoreboard.score;

import lombok.Getter;

@Getter
public enum Point {
    ZERO ("0"),
    FIFTEEN ("15"),
    THIRTY ("30"),
    FORTY ("40"),
    ADVANTAGE ("AD");

    private final String value;

    Point(String value) {
        this.value = value;
    }

    public String getValue() {
        return value;
    }

    public Point next() {
        return switch (this) {
            case ZERO -> FIFTEEN;
            case FIFTEEN -> THIRTY;
            case THIRTY -> FORTY;
            default -> ADVANTAGE;
        };
    }

    public Point previous() {
        return switch (this) {
            case ADVANTAGE -> FORTY;
            default -> this;
        };
    }
}
