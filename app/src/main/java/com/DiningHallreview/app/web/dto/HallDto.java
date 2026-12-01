package com.DiningHallreview.app.web.dto;

/**
 * HallDto.java
 *
 * One hall as the browser sees it. The names match the zod schema in
 * frontend/src/domain.ts, including the nullable hours.
 */
public record HallDto(String id, String name, String hours) {
}
