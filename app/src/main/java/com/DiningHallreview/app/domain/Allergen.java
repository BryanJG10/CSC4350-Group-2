package com.DiningHallreview.app.domain;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

/**
 * Allergen.java
 *
 * One row of the shared Allergen lookup table. This used to be an enum in our
 * model, but the database already stores allergens as their own table and links
 * them to items through MenuItemAllergens, so it is an entity now.
 *
 * The table name is quoted because the database uses PascalCase identifiers.
 */
@Entity
@Table(name = "\"Allergen\"")
public class Allergen {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    // the label the browser shows, such as "Tree nuts"
    private String name;

    public Allergen() {
        // empty constructor for JPA
    }

    public Allergen(String name) {
        this.name = name;
    }

    public Integer getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }
}
