package com.DiningHallreview.app.domain;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

/**
 * UserAccount.java
 *
 * A row from the shared User table. The class is not called User because other
 * libraries in the stack define their own User type, and two classes with the
 * same name read badly side by side.
 *
 * There is no sign-in. The table exists because a review has to point at an
 * author, and the seeded sample reviews need somewhere to point. The password
 * column is unused and holds a placeholder on those rows.
 */
@Entity
@Table(name = "\"User\"")
public class UserAccount {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @Column(nullable = false, unique = true)
    private String email;

    private String firstName;
    private String lastName;

    // unused until sign-in exists; seeded rows hold a placeholder
    private String password;

    public UserAccount() {
        // empty constructor for JPA
    }

    public UserAccount(String email, String firstName, String lastName, String password) {
        this.email = email;
        this.firstName = firstName;
        this.lastName = lastName;
        this.password = password;
    }

    public Integer getId() {
        return id;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getFirstName() {
        return firstName;
    }

    public void setFirstName(String firstName) {
        this.firstName = firstName;
    }

    public String getLastName() {
        return lastName;
    }

    public void setLastName(String lastName) {
        this.lastName = lastName;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    // what a review shows as the author
    public String getDisplayName() {
        String first = firstName == null ? "" : firstName;
        String last = lastName == null ? "" : lastName;
        return (first + " " + last).trim();
    }
}
