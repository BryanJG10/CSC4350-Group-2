
package com.DiningHallreview.app.repository;

import com.DiningHallreview.app.entity.DietCategoryEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.Optional;

@Repository
public interface DietCategoryRepository
        extends JpaRepository<DietCategoryEntity, Integer> {

    Optional<DietCategoryEntity> findByNameIgnoreCase(String name);
}

