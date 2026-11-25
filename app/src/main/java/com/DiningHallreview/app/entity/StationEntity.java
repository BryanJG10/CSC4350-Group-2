
package com.DiningHallreview.app.entity;

import jakarta.persistence.*;

@Entity
@Table(name = "\"Station\"", schema = "public")
public class StationEntity {

    @Id
    @Column(name = "id")
    private Integer id;

    @Column(name = "name")
    private String name;

    @Column(name = "address")
    private String address;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "dining_hall_id", nullable = false)
    private DiningHallEntity diningHall;

    protected StationEntity() {
    }

    public Integer getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public String getAddress() {
        return address;
    }

    public DiningHallEntity getDiningHall() {
        return diningHall;
    }
}

