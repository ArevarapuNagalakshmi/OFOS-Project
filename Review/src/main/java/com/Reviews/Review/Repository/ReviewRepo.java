package com.Reviews.Review.Repository;

import com.Reviews.Review.Entity.ReviewEntity;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ReviewRepo extends JpaRepository<ReviewEntity,Long> {
    ReviewEntity findByid(Long id);
}
