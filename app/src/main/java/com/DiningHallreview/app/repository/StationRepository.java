package com.DiningHallreview.app.repository;

import com.DiningHallreview.app.domain.Station;
import org.springframework.data.jpa.repository.JpaRepository;

/**
 * StationRepository.java
 *
 * Reads the stations for the catalog. Filtering by hall happens in the browser,
 * the same way mock mode does it.
 */
public interface StationRepository extends JpaRepository<Station, Integer> {
}
