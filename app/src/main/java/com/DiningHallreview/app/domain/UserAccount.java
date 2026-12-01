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
 * A row from the shared User table. The class is not called User because
 * Spring Security has its own User type and the two would be confusing in the
 * auth code later.
 *
 * The table has a first and last name rather than a display name, a plain
 * password column rather than a hash column name, and no role column at all,
 * so the auth plan's role and password hashing have nowhere to go yet.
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

    // the column is just "password"; nothing hashes it yet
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
