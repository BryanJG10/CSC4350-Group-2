
package com.DiningHallreview.app.repository;

import com.DiningHallreview.app.entity.ReviewEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface ReviewRepository
        extends JpaRepository<ReviewEntity, Integer> {

    List<ReviewEntity> findByMenuItem_Id(Integer menuItemId);

    List<ReviewEntity> findByUser_Id(Integer userId);

    List<ReviewEntity> findByMenuItem_IdOrderByCreatedAtDesc(
            Integer menuItemId);

    long countByMenuItem_Id(Integer menuItemId);
}

