package com.DiningHallreview.app.domain;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.JoinTable;
import jakarta.persistence.ManyToMany;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;

import java.time.LocalDateTime;
import java.util.LinkedHashSet;
import java.util.Set;

/**
 * Review.java
 *
 * A student's review, as the shared schema stores it: stars, a description, a
 * recommended flag, and timestamps. The column named "reccomended" is
 * misspelled in the database and has to keep that spelling here.
 *
 * The two timestamps are "timestamp without time zone", so they are held as
 * LocalDateTime and read as UTC by the mapper.
 *
 * The four review tags live in their own table and are linked through
 * ReviewTags. The reccomended flag is separate: it is what the item page sorts
 * on, and it is one of the tags the student can also pick.
 */
@Entity
@Table(name = "\"Review\"")
public class Review {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @Column(nullable = false)
    private int stars;

    @Column(nullable = false)
    private String description;

    @Column(name = "reccomended", nullable = false)
    private boolean reccomended;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "user_id", nullable = false)
    private UserAccount user;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "menu_item_id", nullable = false)
    private MenuItem menuItem;

    // the tags the student ticked. the join table has its own id column that
    // the database fills in, so only the two keys are written here.
    @ManyToMany(fetch = FetchType.LAZY)
    @JoinTable(name = "\"ReviewTags\"",
            joinColumns = @JoinColumn(name = "review_id"),
            inverseJoinColumns = @JoinColumn(name = "review_tag_id"))
    private Set<ReviewTag> tags = new LinkedHashSet<>();

    @Column(name = "created_at", nullable = false)
    private LocalDateTime createdAt;

    @Column(name = "updated_at", nullable = false)
    private LocalDateTime updatedAt;

    public Review() {
        // empty constructor for JPA
    }

    public Review(MenuItem menuItem, UserAccount user, int stars, String description,
                  boolean reccomended, LocalDateTime createdAt) {
        this.menuItem = menuItem;
        this.user = user;
        this.stars = stars;
        this.description = description;
        this.reccomended = reccomended;
        this.createdAt = createdAt;
        this.updatedAt = createdAt;
    }

    public Integer getId() {
        return id;
    }

    public int getStars() {
        return stars;
    }

    public void setStars(int stars) {
        this.stars = stars;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public boolean isReccomended() {
        return reccomended;
    }

    public void setReccomended(boolean reccomended) {
        this.reccomended = reccomended;
    }

    public UserAccount getUser() {
        return user;
    }

    public void setUser(UserAccount user) {
        this.user = user;
    }

    public MenuItem getMenuItem() {
        return menuItem;
    }

    public void setMenuItem(MenuItem menuItem) {
        this.menuItem = menuItem;
    }

    public Set<ReviewTag> getTags() {
        return tags;
    }

    public void setTags(Set<ReviewTag> tags) {
        this.tags = tags;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(LocalDateTime createdAt) {
        this.createdAt = createdAt;
    }

    public LocalDateTime getUpdatedAt() {
        return updatedAt;
    }

    public void setUpdatedAt(LocalDateTime updatedAt) {
        this.updatedAt = updatedAt;
    }
}
