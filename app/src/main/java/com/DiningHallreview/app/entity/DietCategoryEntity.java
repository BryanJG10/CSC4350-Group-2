
package com.DiningHallreview.app.entity;

import jakarta.persistence.*;

@Entity
@Table(name = "\"DietCategory\"", schema = "public")
public class DietCategoryEntity {

    @Id
    @Column(name = "id")
    private Integer id;

    @Column(name = "name")
    private String name;

    protected DietCategoryEntity() {
    }

    public Integer getId() {
        return id;
    }

    public String getName() {
        return name;
    }
}

