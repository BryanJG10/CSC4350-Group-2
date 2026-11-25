
package com.DiningHallreview.app.repository;

import com.DiningHallreview.app.entity.AllergenEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.Optional;

@Repository
public interface AllergenRepository
        extends JpaRepository<AllergenEntity, Integer> {

    Optional<AllergenEntity> findByNameIgnoreCase(String name);
}

