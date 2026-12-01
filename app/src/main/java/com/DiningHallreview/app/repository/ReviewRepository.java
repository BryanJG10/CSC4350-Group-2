package com.DiningHallreview.app.repository;

import com.DiningHallreview.app.domain.MenuItem;
import com.DiningHallreview.app.domain.Review;
import com.DiningHallreview.app.domain.UserAccount;
import org.springframework.data.jpa.repository.JpaRepository;

/**
 * ReviewRepository.java
 *
 * Reads reviews for the catalog and answers the duplicate check the review form
 * needs. Note that the shared schema has no unique constraint on
 * (user_id, menu_item_id), so this check is the only guard against the same
 * student reviewing one item twice.
 */
public interface ReviewRepository extends JpaRepository<Review, Integer> {

    boolean existsByUserAndMenuItem(UserAccount user, MenuItem menuItem);
}
