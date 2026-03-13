package dev.farhan.catalog.domain.port.in;

import dev.farhan.catalog.domain.model.Order;

import java.util.List;

public interface CreateOrderUseCase {

    Order execute(CreateOrderCommand command);

    record CreateOrderCommand(List<OrderItemRequest> items) {

        public record OrderItemRequest(String productId, int quantity) {
        }
    }
}
