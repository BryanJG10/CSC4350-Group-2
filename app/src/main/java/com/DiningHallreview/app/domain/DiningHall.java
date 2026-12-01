package com.DiningHallreview.app.domain;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import org.hibernate.annotations.JdbcTypeCode;
import org.hibernate.type.SqlTypes;

/**
 * DiningHall.java
 *
 * A hall row from the shared schema. The hall's opening hours live in the
 * schedule column as json, not as a text field, so the browser-facing "hours"
 * string has to be built from it later.
 *
 * ids are database generated, so the slug ids the frontend uses ("patton")
 * have to be produced by the mapper instead.
 */
@Entity
@Table(name = "\"DiningHall\"")
public class DiningHall {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @Column(nullable = false)
    private String name;

    private String street;
    private String city;
    private String state;
    private String country;

    // json, not text. stored as a json string here and handed to the json
    // column by hibernate.
    @JdbcTypeCode(SqlTypes.JSON)
    @Column(nullable = false)
    private String schedule;

    public DiningHall() {
        // empty constructor for JPA
    }

    public DiningHall(String name, String street, String city, String state, String country, String schedule) {
        this.name = name;
        this.street = street;
        this.city = city;
        this.state = state;
        this.country = country;
        this.schedule = schedule;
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

    public String getStreet() {
        return street;
    }

    public void setStreet(String street) {
        this.street = street;
    }

    public String getCity() {
        return city;
    }

    public void setCity(String city) {
        this.city = city;
    }

    public String getState() {
        return state;
    }

    public void setState(String state) {
        this.state = state;
    }

    public String getCountry() {
        return country;
    }

    public void setCountry(String country) {
        this.country = country;
    }

    public String getSchedule() {
        return schedule;
    }

    public void setSchedule(String schedule) {
        this.schedule = schedule;
    }
}
