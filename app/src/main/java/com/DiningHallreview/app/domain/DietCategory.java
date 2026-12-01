package com.DiningHallreview.app.domain;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

/**
 * DietCategory.java
 *
 * One row of the shared DietCategory lookup table, linked to items through
 * MenuItemCategory. Replaces the Diet enum our model used to have.
 */
@Entity
@Table(name = "\"DietCategory\"")
public class DietCategory {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    // "Vegetarian" or "Vegan" in the sample data
    private String name;

    public DietCategory() {
        // empty constructor for JPA
    }

    public DietCategory(String name) {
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
