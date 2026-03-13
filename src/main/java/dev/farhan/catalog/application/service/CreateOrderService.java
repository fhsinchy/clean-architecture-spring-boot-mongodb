package dev.farhan.catalog.application.service;

import dev.farhan.catalog.domain.model.Order;
import dev.farhan.catalog.domain.model.OrderItem;
import dev.farhan.catalog.domain.model.Product;
import dev.farhan.catalog.domain.port.in.CreateOrderUseCase;
import dev.farhan.catalog.domain.port.out.OrderRepository;
import dev.farhan.catalog.domain.port.out.ProductRepository;

import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

public class CreateOrderService implements CreateOrderUseCase {

    private final ProductRepository productRepository;
    private final OrderRepository orderRepository;

    public CreateOrderService(ProductRepository productRepository, OrderRepository orderRepository) {
        this.productRepository = productRepository;
        this.orderRepository = orderRepository;
    }

    @Override
    public Order execute(CreateOrderCommand command) {
        List<OrderItem> orderItems = new ArrayList<>();

        for (CreateOrderCommand.OrderItemRequest itemRequest : command.items()) {
            Product product = productRepository.findById(itemRequest.productId())
                    .orElseThrow(() -> new IllegalArgumentException(
                            "Product not found: " + itemRequest.productId()
                    ));

            product.decreaseStock(itemRequest.quantity());

            orderItems.add(new OrderItem(
                    product.getId(),
                    product.getName(),
                    product.getPrice(),
                    itemRequest.quantity()
            ));

            productRepository.save(product);
        }

        Order order = Order.create(UUID.randomUUID().toString(), orderItems);
        return orderRepository.save(order);
    }
}
