
package com.DiningHallreview.app.dto;

import java.util.List;

public record ReviewDto(
        String id,
        String itemId,
        String author,
        Integer rating,
        String text,
        List<String> tags,
        String createdAt
) {
}

