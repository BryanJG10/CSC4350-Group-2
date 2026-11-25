
package com.DiningHallreview.app;

import com.DiningHallreview.app.dto.*;
import com.DiningHallreview.app.entity.*;
import com.DiningHallreview.app.repository.*;
import com.DiningHallreview.app.service.CatalogService;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Set;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

class CatalogServiceTest {

    private DiningHallRepository diningHallRepository;
    private StationRepository stationRepository;
    private MenuItemRepository menuItemRepository;
    private ReviewRepository reviewRepository;

    private CatalogService catalogService;

    @BeforeEach
    void setUp() {

        diningHallRepository = mock(DiningHallRepository.class);
        stationRepository = mock(StationRepository.class);
        menuItemRepository = mock(MenuItemRepository.class);
        reviewRepository = mock(ReviewRepository.class);

        catalogService = new CatalogService(
                diningHallRepository,
                stationRepository,
                menuItemRepository,
                reviewRepository
        );
    }

    @Test
    void testEmptyCatalog() {

        CatalogDto catalog = catalogService.getCatalog();

        assertTrue(catalog.halls().isEmpty());
        assertTrue(catalog.stations().isEmpty());
        assertTrue(catalog.items().isEmpty());
        assertTrue(catalog.reviews().isEmpty());
    }

    @Test
    void testDiningHallMapping() {

        DiningHallEntity hall = mock(DiningHallEntity.class);

        when(hall.getId()).thenReturn(1);
        when(hall.getName()).thenReturn("Patton");

        when(diningHallRepository.findAll())
                .thenReturn(List.of(hall));

        CatalogDto catalog = catalogService.getCatalog();

        assertEquals(1, catalog.halls().size());
        assertEquals("1", catalog.halls().get(0).id());
        assertEquals("Patton", catalog.halls().get(0).name());
    }

    @Test
    void testStationMapping() {

        DiningHallEntity hall = mock(DiningHallEntity.class);
        StationEntity station = mock(StationEntity.class);

        when(hall.getId()).thenReturn(1);
        when(hall.getName()).thenReturn("Patton");

        when(station.getId()).thenReturn(10);
        when(station.getName()).thenReturn("Grill");
        when(station.getDiningHall()).thenReturn(hall);

        when(diningHallRepository.findAll())
                .thenReturn(List.of(hall));

        when(stationRepository.findAll())
                .thenReturn(List.of(station));

        CatalogDto catalog = catalogService.getCatalog();

        assertEquals(1, catalog.stations().size());
        assertEquals("10", catalog.stations().get(0).id());
        assertEquals("1", catalog.stations().get(0).hallId());
        assertEquals("Grill", catalog.stations().get(0).name());
    }

    @Test
    void testMenuItemMapping() {

        StationEntity station = mock(StationEntity.class);
        MenuItemEntity item = mock(MenuItemEntity.class);

        when(station.getId()).thenReturn(10);
        when(item.getId()).thenReturn(100);
        when(item.getName()).thenReturn("Cheese Pizza");
        when(item.getStation()).thenReturn(station);
        when(item.getAllergens()).thenReturn(Set.of());
        when(item.getDietCategories()).thenReturn(Set.of());

        when(menuItemRepository.findAll())
                .thenReturn(List.of(item));

        CatalogDto catalog = catalogService.getCatalog();

        assertEquals(1, catalog.items().size());

        MenuItemDto result = catalog.items().get(0);

        assertEquals("100", result.id());
        assertEquals("10", result.stationId());
        assertEquals("Cheese Pizza", result.name());
    }

    @Test
    void testAllergenAndDietaryMapping() {

        StationEntity station = mock(StationEntity.class);
        MenuItemEntity item = mock(MenuItemEntity.class);
        AllergenEntity allergen = mock(AllergenEntity.class);
        DietCategoryEntity category = mock(DietCategoryEntity.class);

        when(station.getId()).thenReturn(10);
        when(item.getId()).thenReturn(100);
        when(item.getName()).thenReturn("Cheese Pizza");
        when(item.getStation()).thenReturn(station);

        when(allergen.getName()).thenReturn("Milk");
        when(category.getName()).thenReturn("Vegetarian");

        when(item.getAllergens()).thenReturn(Set.of(allergen));
        when(item.getDietCategories()).thenReturn(Set.of(category));

        when(menuItemRepository.findAll())
                .thenReturn(List.of(item));

        MenuItemDto result = catalogService
                .getCatalog().items().get(0);

        assertEquals(List.of("Milk"), result.allergens());
        assertEquals(List.of("Vegetarian"), result.dietary());
    }

    @Test
    void testUnknownAllergens() {

        StationEntity station = mock(StationEntity.class);
        MenuItemEntity item = mock(MenuItemEntity.class);

        when(station.getId()).thenReturn(10);
        when(item.getId()).thenReturn(100);
        when(item.getName()).thenReturn("Rice");
        when(item.getStation()).thenReturn(station);
        when(item.getAllergens()).thenReturn(Set.of());
        when(item.getDietCategories()).thenReturn(Set.of());

        when(menuItemRepository.findAll())
                .thenReturn(List.of(item));

        MenuItemDto result = catalogService
                .getCatalog().items().get(0);

        assertNull(result.allergens());
    }

    @Test
    void testReviewMapping() {

        UserEntity user = mock(UserEntity.class);
        MenuItemEntity item = mock(MenuItemEntity.class);
        ReviewEntity review = mock(ReviewEntity.class);

        when(user.getFirstName()).thenReturn("Student");
        when(item.getId()).thenReturn(100);

        when(review.getId()).thenReturn(1);
        when(review.getUser()).thenReturn(user);
        when(review.getMenuItem()).thenReturn(item);
        when(review.getStars()).thenReturn(5);
        when(review.getDescription()).thenReturn("Great food!");
        when(review.getRecommended()).thenReturn(true);

        when(review.getCreatedAt()).thenReturn(
                LocalDateTime.of(2026, 11, 25, 12, 0)
        );

        when(reviewRepository.findAll())
                .thenReturn(List.of(review));

        CatalogDto catalog = catalogService.getCatalog();

        assertEquals(1, catalog.reviews().size());

        ReviewDto result = catalog.reviews().get(0);

        assertEquals("1", result.id());
        assertEquals("100", result.itemId());
        assertEquals("Student", result.author());
        assertEquals(5, result.rating());
        assertEquals("Great food!", result.text());
        assertEquals(List.of("Would recommend"), result.tags());
        assertEquals("2026-11-25T12:00:00Z", result.createdAt());
    }
}



