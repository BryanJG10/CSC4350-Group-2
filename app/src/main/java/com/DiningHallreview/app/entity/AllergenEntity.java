
package com.DiningHallreview.app.entity;

import jakarta.persistence.*;

@Entity
@Table(name = "\"Allergen\"", schema = "public")
public class AllergenEntity {

    @Id
    @Column(name = "id")
    private Integer id;

    @Column(name = "name")
    private String name;

    protected AllergenEntity() {
    }

    public Integer getId() {
        return id;
    }

    public String getName() {
        return name;
    }
}

