package com.hima.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.hima.model.Order;

public interface OrderRepository extends JpaRepository<Order, Long> {

}
