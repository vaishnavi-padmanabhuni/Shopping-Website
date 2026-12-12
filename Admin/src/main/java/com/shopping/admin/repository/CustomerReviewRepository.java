package com.shopping.admin.repository;

import com.shopping.admin.entity.CustomerReview;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface CustomerReviewRepository
        extends JpaRepository<CustomerReview, Long> {

    List<CustomerReview> findAllByOrderByCreatedAtDesc();

}
