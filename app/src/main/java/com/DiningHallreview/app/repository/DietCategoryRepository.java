package com.DiningHallreview.app.repository;

import com.DiningHallreview.app.domain.DietCategory;
import org.springframework.data.jpa.repository.JpaRepository;

/**
 * DietCategoryRepository.java
 *
 * The diet lookup table. Same role as AllergenRepository, for the vegetarian
 * and vegan links.
 */
public interface DietCategoryRepository extends JpaRepository<DietCategory, Integer> {
}
