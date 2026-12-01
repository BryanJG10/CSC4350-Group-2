package com.DiningHallreview.app.mapper;

import com.DiningHallreview.app.domain.Allergen;
import com.DiningHallreview.app.domain.DietCategory;
import com.DiningHallreview.app.domain.DiningHall;
import com.DiningHallreview.app.domain.MenuItem;
import com.DiningHallreview.app.domain.Review;
import com.DiningHallreview.app.domain.ReviewTag;
import com.DiningHallreview.app.domain.Station;
import com.DiningHallreview.app.domain.UserAccount;
import com.DiningHallreview.app.web.dto.HallDto;
import com.DiningHallreview.app.web.dto.MenuItemDto;
import com.DiningHallreview.app.web.dto.ReviewDto;
import com.DiningHallreview.app.web.dto.ReviewRequest;
import com.DiningHallreview.app.web.dto.StationDto;
import org.springframework.stereotype.Component;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.time.OffsetDateTime;
import java.time.ZoneId;
import java.time.ZoneOffset;
import java.util.LinkedHashSet;
import java.util.Set;

/**
 * CatalogMapper.java
 *
 * Turns rows from the shared schema into the shapes the browser expects.
 *
 * The two sides line up closely now that the missing columns were added. The
 * three places where they still do not are marked TODO so they are easy to
 * find: the hall hours, and the time zone on the serving window.
 */
@Component
public class CatalogMapper {

    // the campus is in Atlanta, so a serving time is Eastern wall-clock time.
    // nothing in the schema stores a zone, and this is the one place that reads
    // the times as a real instant.
    private static final ZoneId SCHOOL_ZONE = ZoneId.of("America/New_York");

    private static final String WOULD_RECOMMEND = "Would recommend";

    public HallDto toDto(DiningHall hall) {
        // TODO: the hall's hours are in the schedule json, and nothing builds a
        // readable string from it yet. null is allowed by the frontend here.
        return new HallDto(String.valueOf(hall.getId()), hall.getName(), null);
    }

    public StationDto toDto(Station station) {
        return new StationDto(
                String.valueOf(station.getId()),
                String.valueOf(station.getDiningHall().getId()),
                station.getName(),
                station.getDescription());
    }

    public MenuItemDto toDto(MenuItem item) {
        return new MenuItemDto(
                String.valueOf(item.getId()),
                String.valueOf(item.getStation().getId()),
                item.getName(),
                item.getDescription(),
                item.getMeal(),
                item.getServedOn(),
                at(item.getServedOn(), item.getTimeAvailableStart()),
                at(item.getServedOn(), item.getTimeAvailableEnd()),
                dietNames(item.getDietCategories()),
                allergenNames(item.getAllergens()));
    }

    public ReviewDto toDto(Review review) {
        return new ReviewDto(
                String.valueOf(review.getId()),
                String.valueOf(review.getMenuItem().getId()),
                review.getStars(),
                review.getDescription(),
                tagNames(review.getTags()),
                review.getUser().getDisplayName(),
                // the column is timestamp without time zone, and the app stores
                // UTC in it, so reading it back as UTC is correct
                review.getCreatedAt().toInstant(ZoneOffset.UTC));
    }

    /**
     * Builds the row a review form posts. The tags have to be looked up first,
     * because the form sends labels and the join table needs rows.
     */
    public Review toReview(ReviewRequest request, MenuItem item, UserAccount user, Set<ReviewTag> tags) {
        Review review = new Review(
                item,
                user,
                request.rating(),
                request.text() == null ? "" : request.text().trim(),
                hasWouldRecommend(tags),
                LocalDateTime.now(ZoneOffset.UTC));
        review.setTags(tags);
        return review;
    }

    /**
     * The table stores a date and a time of day but no zone, so the two are put
     * back together here. Returns null when either part is missing, which the
     * frontend allows.
     */
    private static OffsetDateTime at(LocalDate day, LocalTime time) {
        if (day == null || time == null) {
            return null;
        }
        return day.atTime(time).atZone(SCHOOL_ZONE).toOffsetDateTime();
    }

    private static boolean hasWouldRecommend(Set<ReviewTag> tags) {
        for (ReviewTag tag : tags) {
            if (WOULD_RECOMMEND.equals(tag.getName())) {
                return true;
            }
        }
        return false;
    }

    private static Set<String> allergenNames(Set<Allergen> allergens) {
        Set<String> names = new LinkedHashSet<>();
        for (Allergen allergen : allergens) {
            names.add(allergen.getName());
        }
        return names;
    }

    private static Set<String> dietNames(Set<DietCategory> categories) {
        Set<String> names = new LinkedHashSet<>();
        for (DietCategory category : categories) {
            names.add(category.getName());
        }
        return names;
    }

    private static Set<String> tagNames(Set<ReviewTag> tags) {
        Set<String> names = new LinkedHashSet<>();
        for (ReviewTag tag : tags) {
            names.add(tag.getName());
        }
        return names;
    }
}
