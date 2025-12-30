package com.ashish.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.ashish.entity.Order;

public interface OrderRepository extends JpaRepository<Order, Long>{

}
