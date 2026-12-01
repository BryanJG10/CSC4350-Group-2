package com.DiningHallreview.app.web.dto;

import java.time.Instant;
import java.util.Set;

/**
 * ReviewDto.java
 *
 * A review as the browser sees it. The id is a string even though the table
 * uses a number, because the frontend schema declares ids as text and would
 * reject a number. createdAt goes out in UTC, which is the format the schema
 * accepts.
 *
 * Tags are plain labels ("Long wait") rather than objects, because the table
 * stores the label and the browser only wants the four words.
 */
public record ReviewDto(
        String id,
        String itemId,
        int rating,
        String text,
        Set<String> tags,
        String author,
        Instant createdAt) {
}
