package com.DiningHallreview.app.repository;

import com.DiningHallreview.app.domain.DiningHall;
import org.springframework.data.jpa.repository.JpaRepository;

/**
 * HallRepository.java
 *
 * Reads the halls. The id type is Integer because the shared table uses
 * database generated integer keys, not the slug strings the browser sees.
 */
public interface HallRepository extends JpaRepository<DiningHall, Integer> {
}
