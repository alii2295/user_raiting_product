package org.example.testmosofty.repository;

import org.example.testmosofty.model.Rating;
import org.springframework.data.jpa.repository.JpaRepository;

public interface RatingRepository extends JpaRepository<Rating, Long> {
    Long countByProductId(Long productId);
}
