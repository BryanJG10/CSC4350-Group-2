
package com.DiningHallreview.app.entity;

import jakarta.persistence.*;
import java.time.LocalTime;
import java.util.Set;
import java.util.HashSet;

@Entity
@Table(name = "\"MenuItem\"", schema = "public")
public class MenuItemEntity {

    @Id
    @Column(name = "id")
    private Integer id;

    @Column(name = "name")
    private String name;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "station_id", nullable = false)
    private StationEntity station;

    @Column(name = "time_avaliable_start")
    private LocalTime timeAvailableStart;

    @Column(name = "time_available_end")
    private LocalTime timeAvailableEnd;

    @ManyToMany(fetch = FetchType.LAZY)
    @JoinTable(
        name = "\"MenuItemAllergens\"",
        schema = "public",
        joinColumns = @JoinColumn(name = "menu_item_id"),
        inverseJoinColumns = @JoinColumn(name = "allergen_id")
    )
    private Set<AllergenEntity> allergens = new HashSet<>();

    @ManyToMany(fetch = FetchType.LAZY)
    @JoinTable(
        name = "\"MenuItemCategory\"",
        schema = "public",
        joinColumns = @JoinColumn(name = "menu_item_id"),
        inverseJoinColumns = @JoinColumn(name = "diet_category_id")
    )
    private Set<DietCategoryEntity> dietCategories = new HashSet<>();

    protected MenuItemEntity() {
    }

    public Integer getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public StationEntity getStation() {
        return station;
    }

    public LocalTime getTimeAvailableStart() {
        return timeAvailableStart;
    }

    public LocalTime getTimeAvailableEnd() {
        return timeAvailableEnd;
    }

    public Set<AllergenEntity> getAllergens() {
        return allergens;
    }

    public Set<DietCategoryEntity> getDietCategories() {
        return dietCategories;
    }
}


