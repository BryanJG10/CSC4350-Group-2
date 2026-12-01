package com.DiningHallreview.app.repository;

import com.DiningHallreview.app.domain.MenuItem;
import org.springframework.data.jpa.repository.JpaRepository;

/**
 * MenuItemRepository.java
 *
 * Reads the items for the catalog. The allergen and diet links are loaded
 * lazily, so whoever maps an item has to still be inside a transaction.
 */
public interface MenuItemRepository extends JpaRepository<MenuItem, Integer> {
}
