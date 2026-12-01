
package com.DiningHallreview.app.service;

import com.DiningHallreview.app.dto.*;
import com.DiningHallreview.app.repository.*;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.time.LocalDate;
import java.time.LocalTime;
import java.time.ZoneId;
import java.time.ZoneOffset;

@Service
@Transactional(readOnly = true)
public class CatalogService {

    private final DiningHallRepository diningHallRepository;
    private final StationRepository stationRepository;
    private final MenuItemRepository menuItemRepository;
    private final ReviewRepository reviewRepository;

    private static final ZoneId DINING_ZONE =
            ZoneId.of("America/New_York");

    public CatalogService(
            DiningHallRepository diningHallRepository,
            StationRepository stationRepository,
            MenuItemRepository menuItemRepository,
            ReviewRepository reviewRepository) {

        this.diningHallRepository = diningHallRepository;
        this.stationRepository = stationRepository;
        this.menuItemRepository = menuItemRepository;
        this.reviewRepository = reviewRepository;
    }

    public CatalogDto getCatalog() {

        LocalDate today = LocalDate.now(DINING_ZONE);

        List<DiningHallDto> halls = diningHallRepository
                .findAll()
                .stream()
                .map(hall -> new DiningHallDto(
                        hall.getId().toString(),
                        hall.getName(),
                        null
                ))
                .toList();

        List<StationDto> stations = stationRepository
                .findAll()
                .stream()
                .map(station -> new StationDto(
                        station.getId().toString(),
                        station.getDiningHall().getId().toString(),
                        station.getName(),
                        ""
                ))
                .toList();

        List<MenuItemDto> items = menuItemRepository
                .findAll()
                .stream()
                .map(item -> {

                    // Temporary fixture for frontend integration.
                    boolean testItem =
                            "Patton - API Test".equals(
                                item.getStation()
                                    .getDiningHall()
                                    .getName()
                            )
                            && "Grilled Chicken Sandwich".equals(
                                item.getName()
                            );

                    return new MenuItemDto(
                            item.getId().toString(),
                            item.getStation().getId().toString(),
                            item.getName(),

                            testItem
                                ? "Grilled chicken served on a toasted bun."
                                : "",

                            testItem ? "Lunch" : null,

                            testItem ? today.toString() : null,

                            testItem
                                ? formatAvailability(
                                    today,
                                    item.getTimeAvailableStart()
                                )
                                : null,

                            testItem
                                ? formatAvailability(
                                    today,
                                    item.getTimeAvailableEnd()
                                )
                                : null,

                            item.getDietCategories()
                                    .stream()
                                    .map(category -> category.getName())
                                    .filter(name -> name != null)
                                    .toList(),

                            item.getAllergens().isEmpty()
                                ? null
                                : item.getAllergens()
                                    .stream()
                                    .map(allergen -> allergen.getName())
                                    .filter(name -> name != null)
                                    .toList()
                    );
                })
                .toList();

        List<ReviewDto> reviews = reviewRepository
                .findAll()
                .stream()
                .map(review -> new ReviewDto(
                        review.getId().toString(),
                        review.getMenuItem().getId().toString(),
                        review.getUser().getFirstName() == null
                                ? "Student"
                                : review.getUser().getFirstName(),
                        review.getStars(),
                        review.getDescription(),
                        Boolean.TRUE.equals(review.getRecommended())
                                ? List.of("Would recommend")
                                : List.of(),
                        review.getCreatedAt()
                                .toInstant(ZoneOffset.UTC)
                                .toString()
                ))
                .toList();

        return new CatalogDto(
                halls,
                stations,
                items,
                reviews
        );
    }

    private String formatAvailability(
            LocalDate date,
            LocalTime time) {

        if (time == null) {
            return null;
        }

        return date.atTime(time)
                .atZone(DINING_ZONE)
                .toOffsetDateTime()
                .toString();
    }
}
