package com.DiningHallreview.app.domain;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;

/**
 * Station.java
 *
 * A station inside a hall. It has both an address (where it physically sits)
 * and a description (what it serves); earlier the address had to stand in for
 * the description because the column did not exist.
 */
@Entity
@Table(name = "\"Station\"")
public class Station {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    private String name;
    private String address;

    @Column(nullable = false)
    private String description;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "dining_hall_id", nullable = false)
    private DiningHall diningHall;

    public Station() {
        // empty constructor for JPA
    }

    public Station(String name, String address, String description, DiningHall diningHall) {
        this.name = name;
        this.address = address;
        this.description = description;
        this.diningHall = diningHall;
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

    public String getAddress() {
        return address;
    }

    public void setAddress(String address) {
        this.address = address;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public DiningHall getDiningHall() {
        return diningHall;
    }

    public void setDiningHall(DiningHall diningHall) {
        this.diningHall = diningHall;
    }
}
