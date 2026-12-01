package com.DiningHallreview.app.repository;

import com.DiningHallreview.app.domain.ReviewTag;
import org.springframework.data.jpa.repository.JpaRepository;

/**
 * ReviewTagRepository.java
 *
 * The tag lookup table. The review form posts labels, so this turns "Long wait"
 * back into the row the join table needs.
 */
public interface ReviewTagRepository extends JpaRepository<ReviewTag, Integer> {
}
