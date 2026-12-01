package com.DiningHallreview.app.domain;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;

/**
 * Meal.java
 *
 * The meal period a menu item belongs to. The browser shows and filters on
 * these three words, so the label is the part that travels in json. The
 * constant name is what the meal column stores.
 */
public enum Meal {
    BREAKFAST("Breakfast"),
    LUNCH("Lunch"),
    DINNER("Dinner");

    private final String label;

    Meal(String label) {
        this.label = label;
    }

    @JsonValue
    public String getLabel() {
        return label;
    }

    // json carries the label, so it has to be turned back into a constant
    @JsonCreator
    public static Meal fromLabel(String label) {
        for (Meal meal : values()) {
            if (meal.label.equalsIgnoreCase(label)) {
                return meal;
            }
        }
        throw new IllegalArgumentException("unknown meal: " + label);
    }
}
