package com.DiningHallreview.app.web.dto;

import java.util.List;

/**
 * CatalogResponse.java
 *
 * The whole menu in one response: halls, stations, items and reviews. The page
 * loads everything once, so search, filters and the review counts work without
 * more requests. The frontend validates that every id mentioned here exists in
 * one of the other lists, so all four have to agree.
 */
public record CatalogResponse(
        List<HallDto> halls,
        List<StationDto> stations,
        List<MenuItemDto> items,
        List<ReviewDto> reviews) {
}
