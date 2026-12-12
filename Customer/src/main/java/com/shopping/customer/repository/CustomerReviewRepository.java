
package com.shopping.customer.repository;

import com.shopping.customer.entity.CustomerReview;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;
import java.util.Optional;

public interface CustomerReviewRepository
        extends JpaRepository<CustomerReview, Long> {

    List<CustomerReview> findByProductIdOrderByCreatedAtDesc(
            Long productId
    );

    Optional<CustomerReview> findByCustomerIdAndProductId(
            Long customerId,
            Long productId
    );

    @Query("SELECT AVG(r.rating) FROM CustomerReview r WHERE r.productId = :productId")
    Double getAverageRating(@Param("productId") Long productId);

    long countByProductId(Long productId);
}
