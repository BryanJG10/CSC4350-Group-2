
package com.DiningHallreview.app.repository;

import com.DiningHallreview.app.entity.DiningHallEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface DiningHallRepository
        extends JpaRepository<DiningHallEntity, Integer> {
}

