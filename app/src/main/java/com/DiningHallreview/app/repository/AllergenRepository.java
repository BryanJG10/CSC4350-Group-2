package com.DiningHallreview.app.repository;

import com.DiningHallreview.app.domain.Allergen;
import org.springframework.data.jpa.repository.JpaRepository;

/**
 * AllergenRepository.java
 *
 * The allergen lookup table. The seeder needs it to attach allergens to items
 * through the join table.
 */
public interface AllergenRepository extends JpaRepository<Allergen, Integer> {
}
