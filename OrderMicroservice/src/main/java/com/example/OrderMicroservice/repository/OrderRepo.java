package com.example.OrderMicroservice.repository;

import com.example.OrderMicroservice.entity.Order;
import org.springframework.data.jpa.repository.JpaRepository;

public interface OrderRepo extends JpaRepository<Order, Long> {

}
