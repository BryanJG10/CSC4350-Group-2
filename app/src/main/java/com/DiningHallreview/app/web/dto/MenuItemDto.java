package com.DiningHallreview.app.web.dto;

import com.DiningHallreview.app.domain.Meal;

import java.time.LocalDate;
import java.time.OffsetDateTime;
import java.util.Set;

/**
 * MenuItemDto.java
 *
 * A menu item as the browser expects it. The names come straight from
 * frontend/src/domain.ts.
 *
 * Allergens and dietary tags are plain strings here because the shared tables
 * store them as rows in lookup tables, and the browser only wants the labels.
 */
public record MenuItemDto(
        String id,
        String stationId,
        String name,
        String description,
        Meal meal,
        LocalDate date,
        OffsetDateTime startsAt,
        OffsetDateTime endsAt,
        Set<String> dietary,
        Set<String> allergens) {
}
