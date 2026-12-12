
package com.shopping.admin.repository;

import com.shopping.admin.entity.CustomerOrder;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.EntityGraph;
import java.util.List;

public interface OrderRepository
        extends JpaRepository<CustomerOrder, Long> {

    @EntityGraph(attributePaths = {"customer", "items"})
    List<CustomerOrder> findAllByOrderByOrderDateDesc();
}
