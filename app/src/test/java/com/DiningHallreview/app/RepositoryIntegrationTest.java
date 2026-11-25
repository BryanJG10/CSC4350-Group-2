
package com.DiningHallreview.app;

import com.DiningHallreview.app.repository.*;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.transaction.annotation.Transactional;

@SpringBootTest(properties = "spring.jpa.hibernate.ddl-auto=validate")
@Transactional(readOnly = true)
class RepositoryIntegrationTest {

    @Autowired
    private DiningHallRepository diningHallRepository;

    @Autowired
    private StationRepository stationRepository;

    @Autowired
    private MenuItemRepository menuItemRepository;

    @Autowired
    private ReviewRepository reviewRepository;

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private AllergenRepository allergenRepository;

    @Autowired
    private DietCategoryRepository dietCategoryRepository;

    @Test
    void testDiningHallRepository() {
        System.out.println("Dining halls: "
                + diningHallRepository.findAll().size());
    }

    @Test
    void testStationRepository() {
        System.out.println("Stations: "
                + stationRepository.findAll().size());
    }

    @Test
    void testMenuItemRepository() {
        var items = menuItemRepository.findAll();

        System.out.println("Menu items: " + items.size());

        items.forEach(item -> {
            item.getAllergens().size();
            item.getDietCategories().size();
        });
    }

    @Test
    void testReviewRepository() {
        System.out.println("Reviews: "
                + reviewRepository.findAll().size());
    }

    @Test
    void testUserRepository() {
        System.out.println("Users: "
                + userRepository.findAll().size());
    }

    @Test
    void testAllergenRepository() {
        System.out.println("Allergens: "
                + allergenRepository.findAll().size());
    }

    @Test
    void testDietCategoryRepository() {
        System.out.println("Diet categories: "
                + dietCategoryRepository.findAll().size());
    }
}

