package com.DiningHallreview.app.domain;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

/**
 * ReviewTag.java
 *
 * One row of the ReviewTag lookup table: the four short tags a student can
 * attach to a review. They were an enum until the table was added, because the
 * browser needs to count them and a fixed list of four labels belongs in data,
 * not in code.
 *
 * Reviews point at these through the ReviewTags join table.
 */
@Entity
@Table(name = "\"ReviewTag\"")
public class ReviewTag {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    // the label the browser shows, such as "Long wait"
    @Column(nullable = false, unique = true)
    private String name;

    public ReviewTag() {
        // empty constructor for JPA
    }

    public ReviewTag(String name) {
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
