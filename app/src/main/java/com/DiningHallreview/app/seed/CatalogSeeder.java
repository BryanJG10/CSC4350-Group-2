package com.DiningHallreview.app.seed;

import com.DiningHallreview.app.domain.Allergen;
import com.DiningHallreview.app.domain.DietCategory;
import com.DiningHallreview.app.domain.DiningHall;
import com.DiningHallreview.app.domain.Meal;
import com.DiningHallreview.app.domain.MenuItem;
import com.DiningHallreview.app.domain.Review;
import com.DiningHallreview.app.domain.ReviewTag;
import com.DiningHallreview.app.domain.Station;
import com.DiningHallreview.app.domain.UserAccount;
import com.DiningHallreview.app.repository.AllergenRepository;
import com.DiningHallreview.app.repository.DietCategoryRepository;
import com.DiningHallreview.app.repository.HallRepository;
import com.DiningHallreview.app.repository.MenuItemRepository;
import com.DiningHallreview.app.repository.ReviewRepository;
import com.DiningHallreview.app.repository.ReviewTagRepository;
import com.DiningHallreview.app.repository.StationRepository;
import com.DiningHallreview.app.repository.UserRepository;
import org.springframework.boot.ApplicationArguments;
import org.springframework.boot.ApplicationRunner;
import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.stereotype.Component;

import java.time.Instant;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.time.ZoneOffset;
import java.util.Arrays;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;

/**
 * CatalogSeeder.java
 *
 * Fills an empty database with the sample menu. The rows mirror
 * frontend/src/services/fixtures.ts, so mock mode and the real API show the
 * same thing and a screenshot from either one is truthful.
 *
 * TODO: replace this with a real menu import once the dining halls publish one.
 *
 * The property switch keeps it quiet in tests. H2 tests turn it off in
 * application-test.yaml, and the test that reads the real database turns it off
 * too.
 */
@Component
@ConditionalOnProperty(name = "app.seed-demo-data", matchIfMissing = true)
public class CatalogSeeder implements ApplicationRunner {

    // login is not built, so this cannot be used to sign in
    private static final String PLACEHOLDER_PASSWORD = "placeholder-not-a-real-hash";

    // the day the sample menu is dated. one day is enough to exercise the
    // date column without pretending we know the real menu.
    private static final LocalDate DEMO_DATE = LocalDate.of(2026, 10, 8);

    private final HallRepository hallRepository;
    private final StationRepository stationRepository;
    private final MenuItemRepository menuItemRepository;
    private final AllergenRepository allergenRepository;
    private final DietCategoryRepository dietCategoryRepository;
    private final ReviewTagRepository reviewTagRepository;
    private final UserRepository userRepository;
    private final ReviewRepository reviewRepository;

    public CatalogSeeder(HallRepository hallRepository,
                         StationRepository stationRepository,
                         MenuItemRepository menuItemRepository,
                         AllergenRepository allergenRepository,
                         DietCategoryRepository dietCategoryRepository,
                         ReviewTagRepository reviewTagRepository,
                         UserRepository userRepository,
                         ReviewRepository reviewRepository) {
        this.hallRepository = hallRepository;
        this.stationRepository = stationRepository;
        this.menuItemRepository = menuItemRepository;
        this.allergenRepository = allergenRepository;
        this.dietCategoryRepository = dietCategoryRepository;
        this.reviewTagRepository = reviewTagRepository;
        this.userRepository = userRepository;
        this.reviewRepository = reviewRepository;
    }

    @Override
    public void run(ApplicationArguments args) {
        if (hallRepository.count() > 0) {
            return; // already seeded
        }

        DiningHall patton = hallRepository.save(new DiningHall(
                "Patton", "Allgood Hall", "Atlanta", "GA", "USA", weeklySchedule("7:00-21:00")));
        DiningHall central = hallRepository.save(new DiningHall(
                "Piedmont Central", "85 Piedmont Ave", "Atlanta", "GA", "USA", weeklySchedule("0:00-23:59")));
        DiningHall north = hallRepository.save(new DiningHall(
                "Piedmont North", "120 Piedmont Ave", "Atlanta", "GA", "USA", weeklySchedule("8:00-20:00")));

        Station grill = stationRepository.save(
                new Station("Grill", "Patton, second floor", "Burgers, bowls and sides", patton));
        Station plant = stationRepository.save(
                new Station("Plant Kitchen", "Patton, second floor", "Plant-based options", patton));
        Station centralKitchen = stationRepository.save(
                new Station("Central Kitchen", "Piedmont Central, main floor", "Everyday favorites", central));
        Station northKitchen = stationRepository.save(
                new Station("North Kitchen", "Piedmont North, main floor", "Seasonal menu", north));

        // the lookup tables the items point at
        Allergen milk = allergenRepository.save(new Allergen("Milk"));
        Allergen wheat = allergenRepository.save(new Allergen("Wheat"));
        Allergen soy = allergenRepository.save(new Allergen("Soy"));
        allergenRepository.save(new Allergen("Eggs"));
        allergenRepository.save(new Allergen("Peanuts"));
        allergenRepository.save(new Allergen("Tree nuts"));
        allergenRepository.save(new Allergen("Fish"));
        allergenRepository.save(new Allergen("Shellfish"));
        allergenRepository.save(new Allergen("Sesame"));

        DietCategory vegetarian = dietCategoryRepository.save(new DietCategory("Vegetarian"));
        DietCategory vegan = dietCategoryRepository.save(new DietCategory("Vegan"));

        // the four labels the review form offers, in the order the browser shows them
        ReviewTag longWait = reviewTagRepository.save(new ReviewTag("Long wait"));
        reviewTagRepository.save(new ReviewTag("Shortage"));
        ReviewTag veganOption = reviewTagRepository.save(new ReviewTag("Vegan option"));
        ReviewTag wouldRecommend = reviewTagRepository.save(new ReviewTag("Would recommend"));

        // the join tables cannot say "nobody has checked this item", so the two
        // items whose allergens were unknown in the fixtures just come out empty
        MenuItem chickenBowl = menuItemRepository.save(item(
                "Grilled chicken bowl", "Grilled chicken, rice and vegetables.", Meal.LUNCH,
                grill, LocalTime.of(11, 0), LocalTime.of(14, 0), set(), set(milk)));
        MenuItem beanBurger = menuItemRepository.save(item(
                "Black bean burger", "Black bean patty on a wheat bun.", Meal.LUNCH,
                grill, LocalTime.of(11, 0), LocalTime.of(14, 0), set(vegetarian), set(wheat)));
        menuItemRepository.save(item(
                "Roasted vegetables", "A selection of roasted seasonal vegetables.", Meal.LUNCH,
                grill, null, null, set(vegan, vegetarian), set()));
        MenuItem riceBowl = menuItemRepository.save(item(
                "Vegetable rice bowl", "Rice, greens and roasted vegetables.", Meal.LUNCH,
                plant, LocalTime.of(11, 0), LocalTime.of(14, 0), set(vegan, vegetarian), set()));
        MenuItem tofuBowl = menuItemRepository.save(item(
                "Tofu bowl", "Tofu and vegetables over rice.", Meal.DINNER,
                plant, LocalTime.of(17, 0), LocalTime.of(20, 0), set(vegan, vegetarian), set(soy)));
        MenuItem centralBowl = menuItemRepository.save(item(
                "Vegetable rice bowl", "A different recipe served at Piedmont Central.", Meal.LUNCH,
                centralKitchen, LocalTime.of(11, 0), LocalTime.of(14, 0), set(vegetarian), set(milk)));
        menuItemRepository.save(item(
                "Breakfast oats", "Warm oatmeal.", Meal.BREAKFAST,
                centralKitchen, LocalTime.of(7, 0), LocalTime.of(10, 0), set(), set()));
        MenuItem dailyBowl = menuItemRepository.save(item(
                "Daily bowl", "Menu details have not been supplied.", Meal.LUNCH,
                northKitchen, null, null, set(), set()));

        // the four names the sample reviews are written under
        UserAccount alex = userRepository.save(
                new UserAccount("alex@example.com", "Alex", "Rivera", PLACEHOLDER_PASSWORD));
        UserAccount sam = userRepository.save(
                new UserAccount("sam@example.com", "Sam", "Okafor", PLACEHOLDER_PASSWORD));
        UserAccount jo = userRepository.save(
                new UserAccount("jo@example.com", "Jo", "Park", PLACEHOLDER_PASSWORD));
        UserAccount kai = userRepository.save(
                new UserAccount("kai@example.com", "Kai", "Nguyen", PLACEHOLDER_PASSWORD));

        reviewRepository.saveAll(List.of(
                review(chickenBowl, alex, 5, "Fresh and filling.", "2026-10-08T16:00:00Z", set(wouldRecommend)),
                review(chickenBowl, sam, 4, "Long wait at lunch.", "2026-10-07T16:00:00Z", set(longWait)),
                review(chickenBowl, jo, 4, "", "2026-10-06T16:00:00Z", set()),
                review(beanBurger, kai, 3, "Good flavor.", "2026-10-08T16:00:00Z", set()),
                review(riceBowl, alex, 5, "Lots of vegetables.", "2026-10-08T16:00:00Z", set(wouldRecommend)),
                review(riceBowl, sam, 4, "A good lunch.", "2026-10-07T16:00:00Z", set()),
                review(tofuBowl, jo, 4, "", "2026-10-07T22:00:00Z", set(veganOption)),
                review(centralBowl, kai, 5, "Would try again.", "2026-10-08T16:00:00Z", set()),
                review(dailyBowl, alex, 5, "Ask staff about ingredients.", "2026-10-08T16:00:00Z", set())));
    }

    private MenuItem item(String name, String description, Meal meal, Station station,
                          LocalTime start, LocalTime end,
                          Set<DietCategory> diets, Set<Allergen> allergens) {
        MenuItem item = new MenuItem(name, description, meal, DEMO_DATE, station, start, end);
        item.setDietCategories(diets);
        item.setAllergens(allergens);
        return item;
    }

    private Review review(MenuItem item, UserAccount user, int stars, String text,
                          String createdAt, Set<ReviewTag> tags) {
        Review review = new Review(item, user, stars, text, recommended(tags), at(createdAt));
        review.setTags(tags);
        return review;
    }

    /**
     * The recommended flag duplicates one of the tags, because the item page
     * sorts on the flag while the review form works in tags. Writing both keeps
     * the two readings of the same review from disagreeing.
     */
    private static boolean recommended(Set<ReviewTag> tags) {
        for (ReviewTag tag : tags) {
            if ("Would recommend".equals(tag.getName())) {
                return true;
            }
        }
        return false;
    }

    // the column is json, so the hall needs a small weekly schedule object
    private static String weeklySchedule(String hours) {
        StringBuilder json = new StringBuilder("{");
        String[] days = {"monday", "tuesday", "wednesday", "thursday", "friday", "saturday", "sunday"};
        for (int day = 0; day < days.length; day++) {
            if (day > 0) {
                json.append(",");
            }
            json.append("\"").append(days[day]).append("\":\"").append(hours).append("\"");
        }
        return json.append("}").toString();
    }

    private static LocalDateTime at(String instant) {
        return LocalDateTime.ofInstant(Instant.parse(instant), ZoneOffset.UTC);
    }

    @SafeVarargs
    private static <T> Set<T> set(T... values) {
        return new LinkedHashSet<>(Arrays.asList(values));
    }
}
