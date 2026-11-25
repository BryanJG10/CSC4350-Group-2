
package com.DiningHallreview.app.dto;

import java.util.List;

public record MenuItemDto(
        String id,
        String stationId,
        String name,
        String description,
        String meal,
        String date,
        String startsAt,
        String endsAt,
        List<String> dietary,
        List<String> allergens
) {
}

