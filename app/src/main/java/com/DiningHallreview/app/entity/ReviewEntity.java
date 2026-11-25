
package com.DiningHallreview.app.entity;

import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "\"Review\"", schema = "public")
public class ReviewEntity {

    @Id
    @Column(name = "id")
    private Integer id;

    @Column(name = "stars", nullable = false)
    private Integer stars;

    @Column(name = "description", nullable = false)
    private String description;

    @Column(name = "reccomended", nullable = false)
    private Boolean recommended;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "user_id", nullable = false)
    private UserEntity user;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "menu_item_id", nullable = false)
    private MenuItemEntity menuItem;

    @Column(name = "created_at", nullable = false)
    private LocalDateTime createdAt;

    @Column(name = "updated_at", nullable = false)
    private LocalDateTime updatedAt;

    protected ReviewEntity() {
    }

    public Integer getId() {
        return id;
    }

    public Integer getStars() {
        return stars;
    }

    public String getDescription() {
        return description;
    }

    public Boolean getRecommended() {
        return recommended;
    }

    public UserEntity getUser() {
        return user;
    }

    public MenuItemEntity getMenuItem() {
        return menuItem;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }

    public LocalDateTime getUpdatedAt() {
        return updatedAt;
    }
}

