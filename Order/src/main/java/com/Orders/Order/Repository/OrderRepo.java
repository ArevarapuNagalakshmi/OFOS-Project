package com.Orders.Order.Repository;

import com.Orders.Order.Entity.Orders;
import org.springframework.data.jpa.repository.JpaRepository;

public interface OrderRepo extends JpaRepository<Orders,Long> {
    Orders findByorderId(Long orderId);
}
