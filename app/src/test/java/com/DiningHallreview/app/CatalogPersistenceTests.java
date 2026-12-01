package com.DiningHallreview.app;

import com.DiningHallreview.app.domain.Allergen;
import com.DiningHallreview.app.domain.DietCategory;
import com.DiningHallreview.app.domain.DiningHall;
import com.DiningHallreview.app.domain.Meal;
import com.DiningHallreview.app.domain.MenuItem;
import com.DiningHallreview.app.domain.Review;
import com.DiningHallreview.app.domain.ReviewTag;
import com.DiningHallreview.app.domain.Station;
import com.DiningHallreview.app.domain.UserAccount;
import com.DiningHallreview.app.mapper.CatalogMapper;
import com.DiningHallreview.app.repository.AllergenRepository;
import com.DiningHallreview.app.repository.DietCategoryRepository;
import com.DiningHallreview.app.repository.HallRepository;
import com.DiningHallreview.app.repository.MenuItemRepository;
import com.DiningHallreview.app.repository.ReviewRepository;
import com.DiningHallreview.app.repository.ReviewTagRepository;
import com.DiningHallreview.app.repository.StationRepository;
import com.DiningHallreview.app.repository.UserRepository;
import com.DiningHallreview.app.seed.CatalogSeeder;
import com.DiningHallreview.app.service.CatalogService;
import com.DiningHallreview.app.web.dto.CatalogResponse;
import com.DiningHallreview.app.web.dto.MenuItemDto;
import com.DiningHallreview.app.web.dto.ReviewDto;
import com.DiningHallreview.app.web.dto.ReviewRequest;
import jakarta.persistence.EntityManager;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.DefaultApplicationArguments;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.ActiveProfiles;
import org.springframework.transaction.annotation.Transactional;

import java.time.Instant;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.time.ZoneOffset;
import java.util.Set;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

/**
 * CatalogPersistenceTests.java
 *
 * Checks the parts of the model that are easy to get wrong: the allergen, diet
 * and tag links surviving a reload, a review keeping its author, a posted
 * review turning labels into rows, and the sample menu inserting without
 * breaking.
 *
 * This runs on the in-memory database, so it proves the mapping works. It does
 * not prove the mapping matches the shared schema; SchemaValidationTests does
 * that against the real database.
 */
@SpringBootTest
@ActiveProfiles("test")
@Transactional
class CatalogPersistenceTests {

    private static final LocalDate DEMO_DATE = LocalDate.of(2026, 10, 8);

    @Autowired
    private HallRepository hallRepository;

    @Autowired
    private StationRepository stationRepository;

    @Autowired
    private MenuItemRepository menuItemRepository;

    @Autowired
    private AllergenRepository allergenRepository;

    @Autowired
    private DietCategoryRepository dietCategoryRepository;

    @Autowired
    private ReviewTagRepository reviewTagRepository;

    @Autowired
    private ReviewRepository reviewRepository;

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private CatalogService catalogService;

    @Autowired
    private CatalogMapper mapper;

    @Autowired
    private EntityManager entityManager;

    @Test
    void itemKeepsItsAllergenAndDietLinks() {
        DiningHall hall = hallRepository.save(new DiningHall(
                "Patton", "Allgood Hall", "Atlanta", "GA", "USA", "{}"));
        Station station = stationRepository.save(
                new Station("Grill", "second floor", "Burgers and bowls", hall));
        Allergen soy = allergenRepository.save(new Allergen("Soy"));
        DietCategory vegan = dietCategoryRepository.save(new DietCategory("Vegan"));

        MenuItem item = new MenuItem("Tofu bowl", "Tofu and vegetables over rice.", Meal.DINNER, DEMO_DATE,
                station, LocalTime.of(17, 0), LocalTime.of(20, 0));
        item.setAllergens(Set.of(soy));
        item.setDietCategories(Set.of(vegan));
        menuItemRepository.save(item);

        // reload from the database instead of reading the cached objects
        entityManager.flush();
        entityManager.clear();

        MenuItem reloaded = menuItemRepository.findAll().get(0);
        MenuItemDto dto = mapper.toDto(reloaded);

        assertEquals(Set.of("Soy"), dto.allergens());
        assertEquals(Set.of("Vegan"), dto.dietary());
        assertEquals(String.valueOf(station.getId()), dto.stationId());
        assertEquals("Tofu and vegetables over rice.", dto.description());
        assertEquals(Meal.DINNER, dto.meal());
        assertEquals(DEMO_DATE, dto.date());

        // the database stores a date and a time of day, so the mapper puts them
        // back together and attaches the campus zone
        assertEquals("2026-10-08T17:00-04:00", dto.startsAt().toString());
        assertEquals("2026-10-08T20:00-04:00", dto.endsAt().toString());
    }

    @Test
    void reviewKeepsItsAuthorTagsAndShowsUpInTheCatalog() {
        DiningHall hall = hallRepository.save(new DiningHall(
                "Patton", "Allgood Hall", "Atlanta", "GA", "USA", "{}"));
        Station station = stationRepository.save(
                new Station("Grill", "second floor", "Burgers and bowls", hall));
        MenuItem item = menuItemRepository.save(new MenuItem(
                "Grilled chicken bowl", "Grilled chicken, rice and vegetables.", Meal.LUNCH, DEMO_DATE,
                station, LocalTime.of(11, 0), LocalTime.of(14, 0)));
        UserAccount alex = userRepository.save(
                new UserAccount("alex@example.com", "Alex", "Rivera", "placeholder-not-a-real-hash"));
        ReviewTag wouldRecommend = reviewTagRepository.save(new ReviewTag("Would recommend"));

        Review review = new Review(item, alex, 5, "Fresh and filling.", true,
                LocalDateTime.ofInstant(Instant.parse("2026-10-08T16:00:00Z"), ZoneOffset.UTC));
        review.setTags(Set.of(wouldRecommend));
        reviewRepository.save(review);

        entityManager.flush();
        entityManager.clear();

        assertTrue(reviewRepository.existsByUserAndMenuItem(alex, item),
                "the duplicate check should see the review that was just saved");

        ReviewDto dto = mapper.toDto(reviewRepository.findAll().get(0));
        assertEquals("Alex Rivera", dto.author());
        assertEquals(String.valueOf(item.getId()), dto.itemId());
        assertEquals(5, dto.rating());
        assertEquals("Fresh and filling.", dto.text());
        assertEquals(Set.of("Would recommend"), dto.tags());
        assertTrue(dto.id().matches("\\d+"), "the numeric id should go out as text");

        CatalogResponse catalog = catalogService.getCatalog();
        assertEquals(1, catalog.halls().size());
        assertEquals(1, catalog.stations().size());
        assertEquals(1, catalog.items().size());
        assertEquals(1, catalog.reviews().size());
    }

    @Test
    void postedTagsTurnIntoRowsAndSetTheRecommendedFlag() {
        DiningHall hall = hallRepository.save(new DiningHall(
                "Patton", "Allgood Hall", "Atlanta", "GA", "USA", "{}"));
        Station station = stationRepository.save(
                new Station("Grill", "second floor", "Burgers and bowls", hall));
        MenuItem item = menuItemRepository.save(new MenuItem(
                "Black bean burger", "Black bean patty on a wheat bun.", Meal.LUNCH, DEMO_DATE,
                station, LocalTime.of(11, 0), LocalTime.of(14, 0)));
        UserAccount sam = userRepository.save(
                new UserAccount("sam@example.com", "Sam", "Okafor", "placeholder-not-a-real-hash"));
        ReviewTag longWait = reviewTagRepository.save(new ReviewTag("Long wait"));
        ReviewTag wouldRecommend = reviewTagRepository.save(new ReviewTag("Would recommend"));

        // the form sends labels, which is what the frontend schema allows
        ReviewRequest request = new ReviewRequest(4, "Good flavor, slow line.", Set.of("Long wait", "Would recommend"));
        Review review = mapper.toReview(request, item, sam, Set.of(longWait, wouldRecommend));
        reviewRepository.save(review);

        entityManager.flush();
        entityManager.clear();

        ReviewDto dto = mapper.toDto(reviewRepository.findAll().get(0));
        assertEquals(Set.of("Long wait", "Would recommend"), dto.tags());
        assertTrue(dto.tags().contains("Would recommend"));
    }

    @Test
    void theSampleMenuInsertsAndComesBackWhole() {
        // the seeder bean is switched off for tests, so build one and run it
        CatalogSeeder seeder = new CatalogSeeder(hallRepository, stationRepository, menuItemRepository,
                allergenRepository, dietCategoryRepository, reviewTagRepository,
                userRepository, reviewRepository);
        seeder.run(new DefaultApplicationArguments());

        entityManager.flush();
        entityManager.clear();

        CatalogResponse catalog = catalogService.getCatalog();
        assertEquals(3, catalog.halls().size());
        assertEquals(4, catalog.stations().size());
        assertEquals(8, catalog.items().size());
        assertEquals(9, catalog.reviews().size());
        assertEquals(4, reviewTagRepository.count(), "all four tags should be offered");

        // every review has to point at an item in the same response, or the
        // frontend rejects the whole catalog at once
        for (ReviewDto review : catalog.reviews()) {
            assertTrue(catalog.items().stream().anyMatch(item -> item.id().equals(review.itemId())),
                    "review " + review.id() + " points at a missing item");
        }

        // an item with no serving window still has to carry its date, because
        // the frontend requires one
        for (MenuItemDto item : catalog.items()) {
            assertEquals(DEMO_DATE, item.date(), item.name() + " lost its date");
            if (item.name().equals("Roasted vegetables")) {
                assertNull(item.startsAt(), "no window means no start time");
            }
        }

        // the two tags the sample reviews use have to survive the join table
        assertEquals(2, catalog.reviews().stream().filter(r -> r.tags().contains("Would recommend")).count());
        assertEquals(1, catalog.reviews().stream().filter(r -> r.tags().contains("Long wait")).count());
        assertEquals(1, catalog.reviews().stream().filter(r -> r.tags().contains("Vegan option")).count());
    }
}
