package dev.farhan.catalog.adapter.out.persistence;

import dev.farhan.catalog.domain.model.Order;
import dev.farhan.catalog.domain.model.OrderItem;

import java.util.List;

public class OrderMapper {

    public static OrderDocument toDocument(Order order) {
        List<OrderItemDocument> itemDocs = order.getItems().stream()
                .map(item -> new OrderItemDocument(
                        item.getProductId(),
                        item.getProductName(),
                        item.getPrice(),
                        item.getQuantity()
                ))
                .toList();

        return new OrderDocument(
                order.getId(),
                itemDocs,
                order.getTotalAmount(),
                order.getCreatedAt()
        );
    }

    public static Order toDomain(OrderDocument document) {
        List<OrderItem> items = document.getItems().stream()
                .map(doc -> new OrderItem(
                        doc.getProductId(),
                        doc.getProductName(),
                        doc.getPrice(),
                        doc.getQuantity()
                ))
                .toList();

        return Order.create(document.getId(), items);
    }
}
