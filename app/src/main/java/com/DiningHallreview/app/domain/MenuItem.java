package com.DiningHallreview.app.domain;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.JoinTable;
import jakarta.persistence.ManyToMany;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.LinkedHashSet;
import java.util.Set;

/**
 * MenuItem.java
 *
 * An item served at a station. The shared table now carries the three fields
 * the browser needs: a description, the meal it belongs to, and the day it was
 * served. Before those columns existed the mapper had to invent the meal from
 * the clock and leave the date null.
 *
 * Allergens and diet categories are separate tables joined through
 * MenuItemAllergens and MenuItemCategory. Those join tables also carry their
 * own id column, which the database fills in, so hibernate only has to write
 * the two foreign keys.
 */
@Entity
@Table(name = "\"MenuItem\"")
public class MenuItem {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    private String name;

    @Column(nullable = false)
    private String description;

    // stored by constant name ("LUNCH") while the browser still gets the
    // label ("Lunch") from the enum's json value
    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private Meal meal;

    // the column is called served_on; the browser calls the field "date"
    @Column(name = "served_on", nullable = false)
    private LocalDate servedOn;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "station_id", nullable = false)
    private Station station;

    // the column name is misspelled in the database ("avaliable"), so it has to
    // be spelled that way here too
    @Column(name = "time_avaliable_start")
    private LocalTime timeAvailableStart;

    @Column(name = "time_available_end")
    private LocalTime timeAvailableEnd;

    @ManyToMany(fetch = FetchType.LAZY)
    @JoinTable(name = "\"MenuItemAllergens\"",
            joinColumns = @JoinColumn(name = "menu_item_id"),
            inverseJoinColumns = @JoinColumn(name = "allergen_id"))
    private Set<Allergen> allergens = new LinkedHashSet<>();

    @ManyToMany(fetch = FetchType.LAZY)
    @JoinTable(name = "\"MenuItemCategory\"",
            joinColumns = @JoinColumn(name = "menu_item_id"),
            inverseJoinColumns = @JoinColumn(name = "diet_category_id"))
    private Set<DietCategory> dietCategories = new LinkedHashSet<>();

    public MenuItem() {
        // empty constructor for JPA
    }

    public MenuItem(String name, String description, Meal meal, LocalDate servedOn, Station station,
                    LocalTime timeAvailableStart, LocalTime timeAvailableEnd) {
        this.name = name;
        this.description = description;
        this.meal = meal;
        this.servedOn = servedOn;
        this.station = station;
        this.timeAvailableStart = timeAvailableStart;
        this.timeAvailableEnd = timeAvailableEnd;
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

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public Meal getMeal() {
        return meal;
    }

    public void setMeal(Meal meal) {
        this.meal = meal;
    }

    public LocalDate getServedOn() {
        return servedOn;
    }

    public void setServedOn(LocalDate servedOn) {
        this.servedOn = servedOn;
    }

    public Station getStation() {
        return station;
    }

    public void setStation(Station station) {
        this.station = station;
    }

    public LocalTime getTimeAvailableStart() {
        return timeAvailableStart;
    }

    public void setTimeAvailableStart(LocalTime timeAvailableStart) {
        this.timeAvailableStart = timeAvailableStart;
    }

    public LocalTime getTimeAvailableEnd() {
        return timeAvailableEnd;
    }

    public void setTimeAvailableEnd(LocalTime timeAvailableEnd) {
        this.timeAvailableEnd = timeAvailableEnd;
    }

    public Set<Allergen> getAllergens() {
        return allergens;
    }

    public void setAllergens(Set<Allergen> allergens) {
        this.allergens = allergens;
    }

    public Set<DietCategory> getDietCategories() {
        return dietCategories;
    }

    public void setDietCategories(Set<DietCategory> dietCategories) {
        this.dietCategories = dietCategories;
    }
}
