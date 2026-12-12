
package com.shopping.customer.repository;

import com.shopping.customer.entity.OrderItem;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

public interface OrderItemRepository
        extends JpaRepository<OrderItem, Long> {

    @Query("""
        SELECT CASE WHEN COUNT(i) > 0 THEN true ELSE false END
        FROM OrderItem i
        WHERE i.productId = :productId
        AND i.customerOrder.customer.id = :customerId
        AND i.customerOrder.status <> 'Cancelled'
    """)
    boolean hasPurchasedProduct(
            @Param("customerId") Long customerId,
            @Param("productId") Long productId
    );
}
