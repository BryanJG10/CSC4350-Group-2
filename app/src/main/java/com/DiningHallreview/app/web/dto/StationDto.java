package com.DiningHallreview.app.web.dto;

/**
 * StationDto.java
 *
 * A station and the id of the hall it sits in. The hall is flattened to an id
 * because the frontend already has the halls list and only needs the link.
 */
public record StationDto(String id, String hallId, String name, String description) {
}
