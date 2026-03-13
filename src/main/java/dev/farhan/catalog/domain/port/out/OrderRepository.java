package dev.farhan.catalog.domain.port.out;

import dev.farhan.catalog.domain.model.Order;

import java.util.Optional;

public interface OrderRepository {

    Order save(Order order);

    Optional<Order> findById(String id);
}
