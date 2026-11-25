
package com.DiningHallreview.app.repository;

import com.DiningHallreview.app.entity.StationEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface StationRepository
        extends JpaRepository<StationEntity, Integer> {

    List<StationEntity> findByDiningHall_Id(Integer diningHallId);
}

