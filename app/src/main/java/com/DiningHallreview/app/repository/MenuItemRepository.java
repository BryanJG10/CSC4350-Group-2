
package com.DiningHallreview.app.repository;

import com.DiningHallreview.app.entity.MenuItemEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface MenuItemRepository
        extends JpaRepository<MenuItemEntity, Integer> {

    List<MenuItemEntity> findByStation_Id(Integer stationId);

    List<MenuItemEntity> findByStation_DiningHall_Id(
            Integer diningHallId);

    List<MenuItemEntity> findByNameContainingIgnoreCase(
            String name);
}

