
package com.shopping.customer.repository;

import com.shopping.customer.entity.WishlistItem;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface WishlistRepository
        extends JpaRepository<WishlistItem, Long> {

    List<WishlistItem> findByCustomerId(Long customerId);

    Optional<WishlistItem> findByCustomerIdAndProductId(
            Long customerId, Long productId);

    void deleteByCustomerIdAndProductId(
            Long customerId, Long productId);
}
