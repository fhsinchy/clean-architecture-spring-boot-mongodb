package dev.farhan.catalog.adapter.in.web;

import java.util.List;

public record CreateOrderRequest(List<OrderItemRequest> items) {
}
