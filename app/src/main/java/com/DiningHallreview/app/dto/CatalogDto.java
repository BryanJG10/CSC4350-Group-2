
package com.DiningHallreview.app.dto;

import java.util.List;

public record CatalogDto(
        List<DiningHallDto> halls,
        List<StationDto> stations,
        List<MenuItemDto> items,
        List<ReviewDto> reviews
) {
}

